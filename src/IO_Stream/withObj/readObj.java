package IO_Stream.withObj;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class readObj {
    public static void main(String[] args) throws Exception{
        ObjectInputStream readObj = new ObjectInputStream(new FileInputStream("src/IO_Stream/withObj/SaveStudent/student.txt"));

        Student s1 = (Student) readObj.readObject();
        System.out.println("Student = "+ s1.getId() + "-"+ s1.getName());
        readObj.close();
    }
}
