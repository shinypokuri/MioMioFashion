package production;

import production.IFileHandler;
import java.io.*;
import java.util.*;

public class FileHandler implements IFileHandler {

    @Override
    public List<String> read(String filename) {
        List<String> lines = new ArrayList<>();
        try {
            File file = new File(filename);
            if (!file.exists()) return lines;

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) lines.add(sc.nextLine());
            sc.close();
        } catch (IOException e) {
            System.out.println("[Error] Could not read file: " + filename);
        }
        return lines;
    }

    @Override
    public boolean write(String filename, String content, boolean append) {
        try (FileWriter writer = new FileWriter(filename, append)) {
            writer.write(content);
            return true;
        } catch (IOException e) {
            System.out.println("[Error] Could not write to file: " + filename);
            return false;
        }
    }
}
