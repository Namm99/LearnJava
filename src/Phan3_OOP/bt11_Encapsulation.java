package Phan3_OOP;

/**
 * 💻 Student:
 * private fields
 * getter/setter
 * 🔥 Nâng cao:
 * check age > 0 khi set
 */

class testStudent{
    private String name;
    private int age;

    public testStudent(String name, int age) {
        setName(name);
        setAge(age); // dùng setter luôn
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Tên không hợp lệ!");
            this.name = "Unknown";
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age > 0){
            this.age = age;
        } else {
            System.out.println("Tuổi ko hợp lệ!!");
            this.age = -1; //set age default
        }
    }

    @Override
    public String toString() {
        return "testStudent{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

public class bt11_Encapsulation {
    public static void main(String[] args) {
        testStudent s1 = new testStudent("nam", 2);
        testStudent s2 = new testStudent("nam1", 22);
        testStudent s3 = new testStudent("", -23);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}
