package Phan3_OOP;

/**
 * Person
 * Student extends Person
 */

class Person{
    private String name;
    private int age;

    public Person(String name, int age) {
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

    public void showInfo(){
        System.out.println("Name: "+ getName()+ ", age: "+ getAge());
    }
}
class Student1 extends Person{
    private String khoa;

    public Student1(String name, int age, String khoa) {
        super(name, age);
        this.khoa = khoa;
    }

    public String getKhoa() {
        return khoa;
    }

    public void setKhoa(String khoa) {
        this.khoa = khoa;
    }

    @Override
    public String toString() {
        return "Student: [name: "+ getName()+ ",age: "+ getAge()+ ",khoa: "+ getKhoa()+ "]" ;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Khoa: "+ getKhoa());
    }
}

public class bt14_Inheritance {
    public static void main(String[] args) {
        Student1 s1 = new Student1("nam1", 21, "CNTT");
        Student1 s2 = new Student1("nam2", 22, "Kinh tế");
        Student1 s3 = new Student1("nam3", 23, "Luật");
        Person p = new Person("nam", 211);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        p.showInfo();
        s1.showInfo();
    }
}
