package Phan1_Variable;

import java.util.Scanner;

public class bt2 {
    /**
     * Bài 2: Kiểu dữ liệu + ép kiểu
     * 💻 Viết chương trình:
     * tạo double a = 10.5
     * ép sang int
     * in ra cả 2 giá trị
     * 🔥 Nâng cao:
     * nhập 2 số int → chia ra kết quả double
     *
     * Ép rộng(widening): byte → short → int → long → float → double
     * Ép hẹp(narrowwing):  double → float → long → int → short → byte
     */
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        double a = 10.5;
        int b = (int) a;
        System.out.println(a);
        System.out.println(b);

        System.out.println("Enter int x: ");
        int x = sc.nextInt();
        System.out.println("Enter int y: ");
        int y = sc.nextInt();

        double result = (double) x/ (double) y;
        System.out.println("result: "+ result);
    }
}
