import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import interfaces.IFileStorage;

public class FileStorageManager implements IFileStorage {
    
    @Override
    public boolean writeToFile(String path, String data) {
        try {
            if (data == null || data.isEmpty()) {
                System.err.println("Error: Attempting to write null or empty data to: " + path);
                return false;
            }
            
            Path filePath = Paths.get(path);
            File file = filePath.toFile();
            
            // Get absolute path for debugging
            String absolutePath = file.getAbsolutePath();
            System.out.println("Writing to file: " + absolutePath);
            
            // Create parent directories if they don't exist
            File parentDir = file.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                boolean dirsCreated = parentDir.mkdirs();
                System.out.println("Created parent directories: " + dirsCreated + " for " + parentDir.getAbsolutePath());
            }
            
            // Write to file
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(data);
                writer.flush();
                System.out.println("Data written to file. Size: " + data.length() + " characters");
            }
            
            // Verify file was created
            if (file.exists()) {
                long fileSize = file.length();
                System.out.println("File exists. Size: " + fileSize + " bytes");
                if (fileSize > 0) {
                    return true;
                } else {
                    System.err.println("Warning: File was created but is empty: " + absolutePath);
                    return false;
                }
            } else {
                System.err.println("Error: File was not created: " + absolutePath);
                return false;
            }
        } catch (IOException e) {
            System.err.println("Error writing to file: " + path);
            System.err.println("Exception: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public String readFromFile(String path) {
        try {
            Path filePath = Paths.get(path);
            return new String(Files.readAllBytes(filePath));
        } catch (IOException e) {
            System.err.println("Error reading from file: " + path + " - " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public boolean fileExists(String path) {
        return Paths.get(path).toFile().exists();
    }
    
    @Override
    public boolean deleteFile(String path) {
        try {
            Path filePath = Paths.get(path);
            return Files.deleteIfExists(filePath);
        } catch (IOException e) {
            System.err.println("Error deleting file: " + path + " - " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public List<String> listFiles(String directory) {
        List<String> files = new ArrayList<>();
        try {
            Path dirPath = Paths.get(directory);
            if (!Files.exists(dirPath)) {
                return files; // Return empty list if directory doesn't exist
            }
            
            try (Stream<Path> paths = Files.list(dirPath)) {
                paths.filter(Files::isRegularFile)
                     .forEach(path -> files.add(path.getFileName().toString()));
            }
        } catch (IOException e) {
            System.err.println("Error listing files in directory: " + directory + " - " + e.getMessage());
        }
        return files;
    }
}
