# Distributed Image Compression with Hadoop and Apache Spark

This project explores two approaches to distributed image compression using Big Data technologies.

- **Apache Spark (PySpark):** JPEG2000 compression using Pillow.
- **Hadoop MapReduce (Java):** JPEG compression using Java ImageIO.

## Project Structure

- `src/spark/`: PySpark compression script.
- `src/mapreduce/`: Java MapReduce source files and supplied JAR.
- `data/input/`: sample input images.
- `docs/`: original project report and presentation.

## Technologies

- Apache Hadoop (HDFS, YARN, MapReduce)
- Apache Spark and PySpark
- Java and Python
- Pillow and Java ImageIO
- JPEG and JPEG2000

## Spark Pipeline

The Spark script reads images from HDFS, compresses them into JPEG2000 format, and writes the results to:

`/user/hadoop/compressed_images`

Input directory:

`/user/hadoop/input_images`

**Limitation:** The current implementation collects processed image data on the Spark driver before writing it to HDFS. This can cause memory issues with large datasets.

## Hadoop MapReduce Pipeline

The Java implementation reads each image as a complete file using a custom `WholeFileInputFormat`, processes it in a mapper, and applies JPEG compression with a quality setting of 50%.

## Requirements

The original documentation describes this environment:

- Ubuntu 20.04
- Java 8
- Hadoop 3.3.6
- Apache Spark 3.4.4
- PySpark
- Pillow with JPEG2000 support

The environment and execution instructions have not yet been validated on this machine.

## Example Commands (Linux Cluster)

```bash
start-dfs.sh
start-yarn.sh

hdfs dfs -mkdir -p /user/hadoop/input_images
hdfs dfs -put data/input/*.jpg /user/hadoop/input_images/

spark-submit --master yarn --deploy-mode cluster src/spark/jpeg2000_compression.py

hadoop jar src/mapreduce/imagecompressor.jar ImageCompressor /user/hadoop/input_images /user/hadoop/mapreduce_output
```

These commands are intended for a configured Linux Hadoop/Spark cluster, not Windows PowerShell.

## Performance Comparison

No reproducible benchmark results are currently provided. A fair comparison requires testing both pipelines with the same input data and cluster conditions.

## Original Authors and Attribution

Based on the original academic project by:

- Abdelatif Mekri
- Halima Nfidsa
- Imad Eddine Boukader — https://github.com/ispollin
- Nahla Yasmine Mihoubi

**Original repository:**

https://github.com/elaaatif/JPEG-and-JPEG2000-compression-on-Multi-node-cluster-using-hadoop-and-spark

**Project demonstration videos:**

https://youtube.com/playlist?list=PLBJKqLIo6Tc9O80NMt_BO0LDYmf-k-c_T

This repository is based on the credited original work. The original authors retain credit for their contributions. No new license is granted here. Please check the original repository's licensing terms and obtain permission where required before redistributing its code or other materials.