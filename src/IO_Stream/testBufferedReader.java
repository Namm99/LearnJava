package IO_Stream;

import java.io.BufferedReader;
import java.io.FileReader;

public class testBufferedReader {
    public static void main(String[] args) throws Exception {
        //Đọc file
        BufferedReader br = new BufferedReader(new FileReader("./src/IO_Stream/SaveFile/data1.txt"));

        String line;
        while ((line =br.readLine()) != null){
            System.out.println(line);
        }
        br.close();
    }
}
