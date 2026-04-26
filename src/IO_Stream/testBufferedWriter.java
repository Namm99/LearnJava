package IO_Stream;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class testBufferedWriter {
    public static void main(String[] args) throws Exception{
        //ghi file - kiểu cũ
        BufferedWriter bw = new BufferedWriter(new FileWriter("./src/IO_Stream/SaveFile/data1.txt"));
        bw.write("nam");
        bw.newLine();
        bw.write("nam1");
        bw.write("nam2");
        bw.close();
    }

}
