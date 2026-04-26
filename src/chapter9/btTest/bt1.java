package chapter9.btTest;

import java.util.Scanner;

public class bt1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            try {
                System.out.print("Nhap so nguyen x bat ky: ");
                int x = sc.nextInt();
                System.out.print("Ket qua cua 10/x = "+ 10/x);
            }catch (ArithmeticException e){
                System.out.println("x khong chia duoc cho 10 ");
            }catch (Exception e){
                System.out.println("x khong phai là so ");
                sc.nextLine();
            }
        }
    }
}
