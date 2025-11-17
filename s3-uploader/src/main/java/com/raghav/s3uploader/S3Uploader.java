package com.raghav.s3uploader;

import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Response;
import software.amazon.awssdk.services.s3.model.NoSuchKeyException;
import software.amazon.awssdk.services.s3.model.S3Object;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

public class S3Uploader {

    private final S3Client s3;

    public S3Uploader(Region region) {
        this.s3 = S3Client.builder()
                .region(region)
                .build();
    }

    public void list(String bucket) {
        ListObjectsV2Request req = ListObjectsV2Request.builder()
                .bucket(bucket)
                .maxKeys(100)
                .build();

        ListObjectsV2Response res = s3.listObjectsV2(req);
        List<S3Object> objects = res.contents();

        if (objects.isEmpty()) {
            System.out.println("Bucket is empty or no accessible objects found.");
            return;
        }

        System.out.println("Objects in bucket: " + bucket);
        for (S3Object obj : objects) {
            System.out.println(obj.key() + " (size: " + obj.size() + ")");
        }
    }

    public void upload(String bucket, String localPath, String keyName) {
        File file = new File(localPath);
        if (!file.exists()) {
            System.err.println("File not found: " + localPath);
            return;
        }

        PutObjectRequest putReq = PutObjectRequest.builder()
                .bucket(bucket)
                .key(keyName)
                .build();

        s3.putObject(putReq, RequestBody.fromFile(file));
        System.out.println("Uploaded " + localPath + " to s3://" + bucket + "/" + keyName);
    }

    public void download(String bucket, String keyName, String outputPath) {
        try {
            GetObjectRequest getReq = GetObjectRequest.builder()
                    .bucket(bucket)
                    .key(keyName)
                    .build();

            ResponseBytes<GetObjectResponse> objectBytes = s3.getObjectAsBytes(getReq);

            File outFile = Paths.get(outputPath).toFile();
            try (FileOutputStream fos = new FileOutputStream(outFile)) {
                fos.write(objectBytes.asByteArray());
            }

            System.out.println("Downloaded s3://" + bucket + "/" + keyName + " to " + outputPath);
        } catch (NoSuchKeyException e) {
            System.err.println("Object not found: " + keyName);
        } catch (IOException e) {
            System.err.println("I/O error while writing file: " + e.getMessage());
        }
    }

    public void delete(String bucket, String keyName) {
        DeleteObjectRequest delReq = DeleteObjectRequest.builder()
                .bucket(bucket)
                .key(keyName)
                .build();

        s3.deleteObject(delReq);
        System.out.println("Deleted s3://" + bucket + "/" + keyName);
    }

    public void close() {
        s3.close();
    }
}
