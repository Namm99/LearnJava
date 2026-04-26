package Phan5_EXCEPTION;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Bài 21: try-catch
 * chia 10 / 0 → bắt lỗi
 */

public class bt21_TryCatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Nhập a: ");
            int a = sc.nextInt();
            System.out.print("Nhập b: ");
            int b = sc.nextInt();
            int result = a/b;
            System.out.println("Kết quả: "+ result);
        } catch (ArithmeticException e) {
            System.out.println("Lỗi không chia hết cho 0.");
        } catch (InputMismatchException e) {
            System.out.println("Lỗi nhập vô");
        }
    }
}
