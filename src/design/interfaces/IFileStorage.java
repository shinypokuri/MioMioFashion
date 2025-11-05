package design.interfaces;

import java.util.List;

public interface IFileStorage {
    boolean writeToFile(String path, String data);
    String readFromFile(String path);
    boolean fileExists(String path);
    boolean deleteFile(String path);
    List<String> listFiles(String directory);
}