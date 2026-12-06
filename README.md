# Distributed Image Compression with Hadoop MapReduce and Apache Spark

## Personal Repository

**Maintained and published by:** Idriss OUCHAGHOUI

**GitHub Profile:** [OUCHAGHOUI-ID](https://github.com/OUCHAGHOUI-ID)

This repository is part of my personal portfolio, demonstrating my work and learning in Big Data technologies, distributed computing, Apache Hadoop, and Apache Spark.

The original academic project and its authors are acknowledged in the attribution section.

---

## Overview

This project explores distributed image compression using two Big Data processing frameworks: **Apache Hadoop MapReduce** and **Apache Spark**.

It implements two image compression pipelines:

- JPEG compression using Hadoop MapReduce and Java.
- JPEG2000 compression using Apache Spark and Python.

The project demonstrates how distributed computing frameworks can process image data across a multi-node cluster.

## Project Objectives

- Explore distributed image processing using Hadoop and Spark.
- Implement JPEG image compression using Hadoop MapReduce.
- Implement JPEG2000 image compression using Apache Spark.
- Understand distributed data processing and cluster execution.
- Compare the two approaches in terms of architecture and processing considerations.

## Architecture

### 1. Hadoop MapReduce â€“ JPEG Compression

The Hadoop pipeline uses Java and MapReduce to process images stored in HDFS.

Main components:

- Custom `WholeFileInputFormat` to read complete image files.
- Custom `WholeFileRecordReader` to process images as individual records.
- Java ImageIO for image processing and JPEG compression.
- HDFS for distributed input and output storage.

### 2. Apache Spark â€“ JPEG2000 Compression

The Spark pipeline uses PySpark and Pillow to process images stored in HDFS.

Main components:

- Apache Spark for distributed processing.
- PySpark for Python-based data processing.
- Pillow for image manipulation.
- JPEG2000 encoding for compressed image output.
- HDFS for input and output storage.

## Technologies Used

| Category | Technologies |
|---|---|
| Big Data | Apache Hadoop, Apache Spark |
| Processing | MapReduce, PySpark |
| Programming Languages | Java, Python |
| Image Processing | Java ImageIO, Pillow |
| Storage | Hadoop Distributed File System (HDFS) |
| Image Formats | JPEG, JPEG2000 |
| Environment | Linux, Multi-node Cluster |

## Repository Structure

```text
.
â”œâ”€â”€ data/
â”‚   â””â”€â”€ input/
â”‚       â”œâ”€â”€ 20241231_111322.jpg
â”‚       â”œâ”€â”€ 20250107_093226.jpg
â”‚       â””â”€â”€ IMG_20241231_202142_665.jpg
â”œâ”€â”€ docs/
â”‚   â”œâ”€â”€ BIG DATA HADOOP PROJECT.pptx
â”‚   â””â”€â”€ REPORT -Implementation of a Hadoop Multi-Node Cluster and Spark Framework for Image Compression.pdf
â”œâ”€â”€ src/
â”‚   â”œâ”€â”€ mapreduce/
â”‚   â”‚   â”œâ”€â”€ imagecompressor.jar
â”‚   â”‚   â”œâ”€â”€ ImageCompressor.java
â”‚   â”‚   â”œâ”€â”€ WholeFileInputFormat.java
â”‚   â”‚   â””â”€â”€ WholeFileRecordReader.java
â”‚   â””â”€â”€ spark/
â”‚       â””â”€â”€ jpeg2000_compression.py
â”œâ”€â”€ .gitignore
â””â”€â”€ README.md
```

## Requirements

The original project documentation describes the following environment:

- Ubuntu 20.04
- Java 8
- Apache Hadoop 3.3.6
- Apache Spark 3.4.4
- PySpark
- Pillow with JPEG2000 support

A properly configured Hadoop multi-node cluster and Spark environment are required to execute the distributed pipelines.

## Execution Guide

The following commands are examples intended to be executed in a configured Linux Hadoop/Spark environment, not directly in Windows PowerShell.

### 1. Prepare Input Data

Upload the input images to HDFS:

```bash
hdfs dfs -mkdir -p /user/hadoop/input_images
hdfs dfs -put data/input/* /user/hadoop/input_images/
```

### 2. Run the Hadoop MapReduce JPEG Pipeline

```bash
hadoop jar src/mapreduce/imagecompressor.jar ImageCompressor /user/hadoop/input_images /user/hadoop/mapreduce_output
```

### 3. Run the Spark JPEG2000 Pipeline

```bash
spark-submit --master yarn --deploy-mode cluster src/spark/jpeg2000_compression.py
```

## Performance Considerations

The project provides two different approaches to distributed image compression. However, no reproducible benchmark results are currently included.

A meaningful performance comparison would require:

- Identical input images for both pipelines.
- Consistent cluster hardware and resource allocation.
- Measurements of execution time and memory consumption.
- Comparison of output file sizes and image quality.

The Spark driver's use of `collect()` and the Hadoop whole-file input approach are important considerations when scaling to larger image datasets.


## Disclaimer

This repository is maintained as part of my personal technical portfolio. The original academic work and its authors are acknowledged above. The original project materials are preserved with attribution.
