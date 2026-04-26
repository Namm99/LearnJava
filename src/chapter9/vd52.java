package chapter9;

import java.util.Scanner;
import java.util.stream.StreamSupport;

public class vd52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            try {
                System.out.print("Nhap x: ");
                int x = sc.nextInt();
                try{
                    System.out.println("Keu qua 10/x = "+ 10/x);
                    break;
                 }catch (ArithmeticException e){
                    System.out.println("Khong chia duoc!");
                }
            } catch (Exception e){
                System.out.println("Ban phai nhap so!");
                sc.nextLine();
            }
        }
    }
}
