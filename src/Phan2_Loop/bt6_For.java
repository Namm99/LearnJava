package Phan2_Loop;

import java.util.Scanner;

public class bt6_For {
    /**
     * Bài 6: For loop
     * 💻 In:
     * 1 → 100
     * tổng từ 1 → n
     * 🔥 Nâng cao:
     * in bảng cửu chương 2–9
     */
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        //for loop
        for(int i = 1; i <= 100; i++){
            System.out.println(i);
        }

        //tổng từ 1 → n
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int a = 1; a <= n; a++){
            sum += a;
        }
        System.out.println("tổng từ 1 → "+ n +" là: "+ sum);

        //in bảng cửu chương 2–9
        System.out.println("in bảng cửu chương 2–9");
        for(int x = 2; x < 10; x++){
            for(int y = 1; y<= 10; y++){
                System.out.println(x + " x " + y+" = "+ (x*y));
            }
            System.out.println();
        }
    }
}
