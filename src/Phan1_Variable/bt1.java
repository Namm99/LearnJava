package Phan1_Variable;

import java.util.Scanner;

public class bt1 {
    /**
     * Bài 1: Hello World + biến
     * 💻 Viết chương trình:
     * in ra “Hello Java”
     * khai báo:
     * name (String)
     * age (int)
     * in ra: My name is ..., I am ... years old
     * 🔥 Nâng cao:
     * đổi tuổi +5 rồi in lại
     */
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Hello Java");
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        int age5 = age + 5;

        System.out.println("My name is "+ name +", I am "+ age+" years old");
        System.out.println("5 years later your age is: "+ age5);
        sc.close();
    }
}
