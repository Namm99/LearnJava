package testLambda.MoreEx.Ex1;

public class Main {
    public static void main(String[] args) {
        Person p1 = (firstName, lastName) -> System.out.println(firstName+" "+ lastName);
        p1.write("Nam", "Tran");

        Person1 p2 = (firstName, lastName) -> {return firstName+" "+ lastName;};
        String tenNam2 = p2.write("Tran2", "Nam2");
        System.out.println(tenNam2);
    }
}
