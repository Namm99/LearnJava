package IO_Stream.BAiTap.Bai2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception{
//        List<Student> listStudent = new ArrayList<>();
//        listStudent.add(new Student(1,"nam1", 21));
//        listStudent.add(new Student(2,"nam2", 22));
//        listStudent.add(new Student(3,"nam3", 23));
//
//        //write
//        ObjectOutputStream writeStudent = new ObjectOutputStream(new FileOutputStream("src/IO_Stream/BAiTap/Bai2/Savefile2.txt"));
//        writeStudent.writeObject(listStudent);
//        writeStudent.close();
//
//        //read
//        ObjectInputStream readStudent = new ObjectInputStream(new FileInputStream("src/IO_Stream/BAiTap/Bai2/Savefile2.txt"));
//        List<Student> data = (List<Student>) readStudent.readObject();
//        for(Student s: data){
//            System.out.println(s.getId() + "-"+ s.getName()+ "-"+ s.getAge());
//        }
//        readStudent.close();

        List<Student> listStudent = new ArrayList<>();
        listStudent.add(new Student(1,"nam1",21));
        listStudent.add(new Student(2,"nam2",22));
        listStudent.add(new Student(3,"nam3",23));

        ObjectOutputStream writeObj = new ObjectOutputStream(new FileOutputStream("src/IO_Stream/BAiTap/Bai2/Savefile2.txt"));
        writeObj.writeObject(listStudent);
        writeObj.close();

        ObjectInputStream readObj = new ObjectInputStream(new FileInputStream("src/IO_Stream/BAiTap/Bai2/Savefile2.txt"));
        List<Student> data = (List<Student>) readObj.readObject();
        for (Student s: data){
            System.out.println("Student: id - "+ s.getId()+ " - "+ s.getName()+" - " +s.getAge());
        }
        readObj.close();
    }
}
