package chapter10.vd59;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class vd59 {
    public static void main(String[] args) throws IOException {
        FileReader inputStream = null;
        FileWriter outputStream = null;
        System.out.println(System.getProperty("user.dir"));
        try {
//            relative path
            inputStream = new FileReader("./src/chapter10/vd59/inputTest.txt");
//            absolute path
            inputStream = new FileReader("/Users/trannam/Workspace/Java/test/src/chapter10/vd59/inputTest.txt");


            outputStream = new FileWriter("./src/chapter10/vd59/characteroutput.txt");
            int c;
            while ((c = inputStream.read()) != -1) {
                outputStream.write(c);
            }
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
            if (outputStream != null) {
                outputStream.close();
            }
        }
    }
}
