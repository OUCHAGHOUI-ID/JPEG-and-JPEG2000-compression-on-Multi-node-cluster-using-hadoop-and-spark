import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.BytesWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class ImageCompressor {

    public static class ImageCompressMapper
            extends Mapper<Text, BytesWritable, Text, BytesWritable> {

        @Override
        protected void map(Text key, BytesWritable value, Context context)
                throws IOException, InterruptedException {

            // Convert the input bytes into an image.
            byte[] imageData = value.getBytes();
            ByteArrayInputStream bais = new ByteArrayInputStream(imageData);
            BufferedImage image = ImageIO.read(bais);

            if (image == null) {
                // Not a valid image; skip processing.
                return;
            }

            // Prepare a ByteArrayOutputStream to hold the compressed image.
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            // Get an ImageWriter for the JPEG format.
            Iterator<ImageWriter> writers = ImageIO.getImageWritersByFormatName("jpeg");
            if (!writers.hasNext()) {
                throw new IllegalStateException("No JPEG writers found");
            }
            ImageWriter writer = writers.next();

            // Set up the output stream for the writer.
            MemoryCacheImageOutputStream mcios = new MemoryCacheImageOutputStream(baos);
            writer.setOutput(mcios);

            // Set compression parameters.
            ImageWriteParam param = writer.getDefaultWriteParam();
            if (param.canWriteCompressed()) {
                param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
                // Set quality to 50% (range is 0.0 to 1.0); adjust as needed.
                param.setCompressionQuality(0.5f);
            }

            // Write the image in compressed JPEG format.
            writer.write(null, new IIOImage(image, null, null), param);
            writer.dispose();

            // Get the compressed bytes.
            byte[] compressedData = baos.toByteArray();

            // Write out the file name as the key and the compressed image bytes as the value.
            context.write(key, new BytesWritable(compressedData));
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("Usage: ImageCompressor <input path> <output path>");
            System.exit(-1);
        }

        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "Image Compressor");
        job.setJarByClass(ImageCompressor.class);
        
        // Set the mapper and declare that there will be no reducers (map-only job).
        job.setMapperClass(ImageCompressMapper.class);
        job.setNumReduceTasks(0);

        // Specify our custom WholeFileInputFormat.
        job.setInputFormatClass(WholeFileInputFormat.class);

        // Set output key/value classes.
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(BytesWritable.class);

        // Set input and output paths.
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        // Submit the job and wait for it to complete.
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}

