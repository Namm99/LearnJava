package Phan3_OOP;
/**
 * 9: Class + Object
 * 💻 Tạo class Student:
 * name
 * age
 * Trong main:
 * tạo 3 student
 * in ra
 */

class Student{
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

public class bt9_ClassObject {
    public static void main(String[] args) {
        Student s1 = new Student("nam", 21);
        Student s2 = new Student("nam1", 22);
        Student s3 = new Student("nam3", 23);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}
