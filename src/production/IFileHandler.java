package production;

import java.util.List;

public interface IFileHandler {
    List<String> read(String filename);
    boolean write(String filename, String content, boolean append);
}
