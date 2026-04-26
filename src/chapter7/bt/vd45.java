package chapter7.bt;

public class vd45 {
    public static void main(String[] args) {
        System.out.println("Run vd45: ");

        Student st1 = new StudentIT(7,8);
        System.out.println("Student IT it core: "+ st1.getScore());

        Student st2 = new StudentMachine(6,9);
        System.out.println("Student Machine it core: "+ st2.getScore());
    }
}
