package chapter6.RegEx;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class vd40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("vd40.2");


        //Cách 1:
        System.out.println("Enter password: ");
        String password = sc.nextLine();
        Pattern pattern = Pattern.compile(".{6,}");
        Matcher matcher = pattern.matcher(password);
        System.out.println("password valid: "+matcher.matches());

        //Cách 2:
        System.out.println("Enter ID CCCD: ");
        String id = sc.nextLine();
        System.out.println("ID valid."+id.matches("\\d{12}"));

        System.out.println("Enter email: ");
        String email = sc.nextLine();
        System.out.println("email valid."+email.matches("\"^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\\\.[A-Za-z]{2,}$\""));
    }
}
