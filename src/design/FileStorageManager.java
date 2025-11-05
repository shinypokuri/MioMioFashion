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
            Path filePath = Paths.get(path);
            File file = filePath.toFile();
            
            // Create parent directories if they don't exist
            File parentDir = file.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            
            // Write to file
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(data);
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error writing to file: " + path + " - " + e.getMessage());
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
