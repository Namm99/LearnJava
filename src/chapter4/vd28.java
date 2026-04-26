package chapter4;

public class vd28 {
    public static void main(String[] args) {
        System.out.println("vd28");
        Student st1 = new Student();

        Student st2 = new Student("Nam", 22);
        System.out.println("check obj: "+ st2.getName()+ " age "+ st2.getAge());
        st2.setName("newNam");
        st2.setAge(23);
        System.out.println("check obj: "+ st2.getName()+ " age "+ st2.getAge());

    }
}
