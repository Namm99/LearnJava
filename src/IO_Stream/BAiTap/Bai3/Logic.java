package IO_Stream.BAiTap.Bai3;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

import static IO_Stream.BAiTap.Bai3.App.listS;
import static IO_Stream.BAiTap.Bai3.App.sc;

public class Logic {
    static void loadFile(){
        try {
            ObjectInputStream readObj = new ObjectInputStream(new FileInputStream("src/IO_Stream/BAiTap/Bai3/Savefile3.txt"));
            listS = (List<Student>) readObj.readObject();
            readObj.close();
        } catch (Exception e) {
            System.out.println("Chưa có file!");
        }
    }

    static void addStudent(){
        System.out.println("Id: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Name");
        String name = sc.nextLine();

        System.out.println("Age: ");
        int age = sc.nextInt();

        listS.add(new Student(id,name, age));
    }

    static void showStudent(){
        for(Student s: listS){
            System.out.println("Student: id - "+ s.getId()+ " - "+ s.getName()+" - " +s.getAge());
        }
    }

    static void saveFile() throws Exception{
        ObjectOutputStream writeObj = new ObjectOutputStream(new FileOutputStream("src/IO_Stream/BAiTap/Bai3/Savefile3.txt"));
        writeObj.writeObject(listS);
        writeObj.close();
        System.out.println("Đã lưu file");
    }
}
