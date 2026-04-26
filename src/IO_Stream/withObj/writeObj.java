package IO_Stream.withObj;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class writeObj {
    public static void main(String[] args) throws Exception{
        ObjectOutputStream writeObj = new ObjectOutputStream(new FileOutputStream("src/IO_Stream/withObj/SaveStudent/student.txt"));

        Student s1 = new Student(1,"Nam1");

        writeObj.writeObject(s1);
        writeObj.close();
    }
}
