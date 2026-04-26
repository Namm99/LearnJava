package IO_Stream;

import java.nio.file.*;

public class newWriteFile {
    public static void main(String[] args) throws Exception {
        Path path = Paths.get("/Users/trannam/Workspace/Java/test/src/IO_Stream/SaveFile/data1.txt");

        Files.write(path, "TESTTTTTTTTT\nAAAAAA".getBytes());

        System.out.println("Đã ghi xong!");
        System.out.println("Path: " + path.toAbsolutePath());
    }
}