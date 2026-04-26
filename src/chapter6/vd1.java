package chapter6;

import java.util.Scanner;

public class vd1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap name: ");
        String name = sc.nextLine();

        System.out.println("password: ");
        String password = sc.nextLine();

        System.out.println("name: "+ name);
        System.out.println("password: "+ password);

        if(name.equals("nam") && password.length() > 6){
            System.out.println("Valid input");
        } else {
            System.out.println("Invalid input");
        }
        sc.close();
    }
}
