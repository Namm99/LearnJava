package chapter9.btTest;

import java.util.Scanner;

public class bt2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.print("Nhap so nguyen x bat ky: ");
            try{
                int x = sc.nextInt();
                try {
                    System.out.println("Ket qua cua 10/x = "+ 10/x);
                    break;
                }catch (ArithmeticException e){
                    System.out.println("Khong duoc chia cho 0!");

                }
            }catch (Exception e){
                System.out.println("x nhap khong phai la so!!");
                sc.nextLine();
            }
        }
    }
}
