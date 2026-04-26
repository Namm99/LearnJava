package chapter9.btTest;

import java.util.Scanner;

public class bt3 {
    public static int inputNumber(Scanner sc){
        while (true){
            System.out.println("Nhap so nguyen bat ky: ");
            try {
                int x = sc.nextInt();
                return x;
            } catch (Exception e){
                System.out.println("Ban phai nhap so!");
                sc.nextLine();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = inputNumber(sc);
        System.out.println("Ban nhap so: " + x);
    }
}
