# Java AWS S3 Cloud Uploader

Simple CLI Java application to upload, download, list, and delete files in an AWS S3 bucket. Built with AWS SDK for Java v2. Perfect as a Java + Cloud project for applications and internship submissions.

## Features
- Upload a file to an S3 bucket
- Download a file from an S3 bucket
- List objects in a bucket
- Delete an object from a bucket

## Requirements
- Java 17+
- Maven
- AWS credentials configured (environment variables, shared credentials file, or IAM role)

## Setup
1. Clone the repo
2. Configure AWS credentials: `AWS_ACCESS_KEY_ID` and `AWS_SECRET_ACCESS_KEY` (or use `~/.aws/credentials`)
3. Build: `mvn clean package`
4. Run examples:
   - List: `java -jar target/s3-uploader-1.0-SNAPSHOT.jar list <bucket-name>`
   - Upload: `java -jar target/s3-uploader-1.0-SNAPSHOT.jar upload <bucket-name> <local-file-path> [key-name]`
   - Download: `java -jar target/s3-uploader-1.0-SNAPSHOT.jar download <bucket-name> <key-name> <output-path>`
   - Delete: `java -jar target/s3-uploader-1.0-SNAPSHOT.jar delete <bucket-name> <key-name>`

## What to include in your application
- GitHub repository link with README
- A short demo video (1-2 minutes) showing the app running
- One-line summary: "Java CLI app using AWS SDK v2 to manage files in S3 — demonstrates cloud integration and deployment readiness."
