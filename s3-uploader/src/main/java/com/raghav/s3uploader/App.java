package com.raghav.s3uploader;

import software.amazon.awssdk.regions.Region;
import java.nio.file.Paths;

public class App {
    private static void printUsage() {
        System.out.println("Usage: java -jar s3-uploader.jar <command> [args]\n");
        System.out.println("Commands:");
        System.out.println("  list <bucket>");
        System.out.println("  upload <bucket> <local-file-path> [key-name]");
        System.out.println("  download <bucket> <key-name> <output-path>");
        System.out.println("  delete <bucket> <key-name>");
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            printUsage();
            return;
        }

        String command = args[0].toLowerCase();
        // Region: try environment variable AWS_REGION or default to us-east-1
        String regionEnv = System.getenv("AWS_REGION");
        Region region = (regionEnv != null && !regionEnv.isBlank()) ? Region.of(regionEnv) : Region.US_EAST_1;

        S3Uploader uploader = new S3Uploader(region);

        try {
            switch (command) {
                case "list":
                    if (args.length != 2) { printUsage(); break; }
                    uploader.list(args[1]);
                    break;
                case "upload":
                    if (args.length < 3) { printUsage(); break; }
                    String keyName = (args.length >= 4) ? args[3] : Paths.get(args[2]).getFileName().toString();
                    uploader.upload(args[1], args[2], keyName);
                    break;
                case "download":
                    if (args.length != 4) { printUsage(); break; }
                    uploader.download(args[1], args[2], args[3]);
                    break;
                case "delete":
                    if (args.length != 3) { printUsage(); break; }
                    uploader.delete(args[1], args[2]);
                    break;
                default:
                    System.err.println("Unknown command: " + command);
                    printUsage();
            }
        } finally {
            uploader.close();
        }
    }
}
