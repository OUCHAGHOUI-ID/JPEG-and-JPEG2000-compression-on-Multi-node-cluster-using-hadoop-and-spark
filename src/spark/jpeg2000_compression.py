from pyspark.sql import SparkSession
import io
from PIL import Image

# Initialize SparkSession
spark = SparkSession.builder \
    .appName("JPEG2000 Compression") \
    .master("yarn") \
    .getOrCreate()
sc = spark.sparkContext

# HDFS output base path
hdfs_output_base = "hdfs://master:9000/user/hadoop/compressed_images"

# Get Hadoop FileSystem handle from Spark's Java Gateway
conf = sc._jsc.hadoopConfiguration()
fs = sc._jvm.org.apache.hadoop.fs.FileSystem.get(conf)
Path = spark._jvm.org.apache.hadoop.fs.Path  # Java Path class

def save_to_hdfs(filename, data):
    """Save binary data directly to HDFS."""
    # Construct full HDFS path (you may also want to check/create directories)
    full_path = f"{hdfs_output_base}/{filename}"
    path = Path(full_path)
    # Open an output stream to HDFS
    stream = fs.create(path, True)  # 'True' to overwrite if exists
    # Write data as a bytearray
    stream.write(bytearray(data))
    stream.close()

def compress_image(image_bytes):
    try:
        # Open the image from bytes
        img = Image.open(io.BytesIO(image_bytes))
        # Compress the image to JPEG2000 format
        output_buffer = io.BytesIO()
        img.save(output_buffer, format="JPEG2000")
        return output_buffer.getvalue()
    except Exception as e:
        # Optionally log the error here
        return None

# Read images from HDFS
input_path = "hdfs://master:9000/user/hadoop/input_images"
images = sc.binaryFiles(input_path)

# Compress images (mapping image name to its compressed bytes)
compressed_images = images.mapValues(lambda data: compress_image(data))

# Collect the results to the driver (ensure your dataset is small enough)
results = compressed_images.collect()

# Save each compressed image directly to HDFS
for image_name, compressed_data in results:
    if compressed_data:
        # Extract a simple filename (this assumes unique filenames)
        file_name = image_name.split("/")[-1]
        save_to_hdfs(file_name, compressed_data)

# Stop Spark
spark.stop()

