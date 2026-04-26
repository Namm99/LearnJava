package Phan3_OOP;

import java.util.ArrayList;
import java.util.List;

/**
 * Constructor + this
 * 💻 Viết Student:
 * constructor gán name + age
 * dùng this
 * 🔥 Nâng cao:
 * tạo danh sách Student
 */

class SinhVien{
    private String name;
    private int age;

    public SinhVien(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "SinhVien{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

public class bt10_ConstructorThis {
    public static void main(String[] args) {
        List<SinhVien> listSv =new  ArrayList<>();
        listSv.add(new SinhVien("nam1", 21));
        listSv.add(new SinhVien("nam2", 22));
        listSv.add(new SinhVien("nam3", 23));

        for (SinhVien sv: listSv){
            System.out.println(sv);
        }
    }

}
