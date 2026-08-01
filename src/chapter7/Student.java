package chapter7;

/**
 * local: method, constructor, block {} | Chỉ dùng trong block đó, mất khi method chạy xong
 * instance: class, ngoài method | Mỗi object có một bản riêng
 * static: Trong class, ngoài method, có static | tạo khi trương trình chạy, huỷ khi chương trình kết thúc
 */

class Student {
    String name;           // instance variable
    static int count = 0;  // static variable

    Student(String name) {
        this.name = name;
        count++;
    }

    void introduce() {
        int age = 20;      // local variable
        System.out.println(name + " - " + age);
    }

    public static void main(String[] args) {
        Student a = new Student("An");
        Student b = new Student("Nam");
        Student c = new Student("Nam1");

        a.name = "An Nguyễn";      // chỉ đổi dữ liệu của a
        System.out.println(Student.count); // 2, dùng chung cho cả class
    }
}
