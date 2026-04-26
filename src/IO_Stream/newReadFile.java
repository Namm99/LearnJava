package IO_Stream;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class newReadFile {
    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Paths.get("src/IO_Stream/SaveFile/data1.txt"));
        for(String line: lines){
            System.out.println(line);
        }
    }
}
