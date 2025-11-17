# Sample usage

1. Build
```
mvn clean package
```

2. List objects
```
java -jar target/s3-uploader-1.0-SNAPSHOT.jar list my-bucket-name
```

3. Upload
```
java -jar target/s3-uploader-1.0-SNAPSHOT.jar upload my-bucket-name /home/user/picture.jpg
```

4. Download
```
java -jar target/s3-uploader-1.0-SNAPSHOT.jar download my-bucket-name picture.jpg /home/user/picture-downloaded.jpg
```

5. Delete
```
java -jar target/s3-uploader-1.0-SNAPSHOT.jar delete my-bucket-name picture.jpg
```
