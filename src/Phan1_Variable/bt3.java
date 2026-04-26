package Phan1_Variable;

import java.util.Scanner;

public class bt3 {
    /**
     * Bài 3: Toán tử
     * 💻 Nhập 2 số:
     * tính + - * /
     * in ra từng kết quả
     */
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter a: ");
        double a = sc.nextDouble();
        System.out.println("Enter b: ");
        double b = sc.nextDouble();

        double resultAddition = a + b;
        double resultSubtraction = a - b;
        double resultMul = a * b;

        System.out.println("a + b = "+ resultAddition);
        System.out.println("a - b = "+ resultSubtraction);
        System.out.println("a * b = "+ resultMul);

        //test try-catch
        try {
            double resultDivision = a / b;
            System.out.println("a / b = "+ resultDivision); // Vô cực sẽ ko bắt được catch
        }catch (Exception e){
            System.out.println("Error");
        }
    }
}
