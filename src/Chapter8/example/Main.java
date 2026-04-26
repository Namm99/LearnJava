package Chapter8.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Run test Student");
        Student st1 = new Student("01", "nam", 23, 7.8);
        System.out.println(st1);
        st1.setGrade();
        System.out.println(st1);

        System.out.println("Run test Person");
        Person p1 = new Person("01", "nam", 23);
        System.out.println(p1);
    }
}
