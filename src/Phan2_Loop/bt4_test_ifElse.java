package Phan2_Loop;

import java.util.Scanner;

public class bt4_test_ifElse {
    /**
     *Bài 4: If-else
     * 💻 Nhập điểm
     * = 8 → Giỏi
     * 6–8 → Khá
     * <6 → Yếu
     * 🔥 Nâng cao:
     * thêm điều kiện “điểm âm hoặc >10 → sai dữ liệu”
     */
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Nhập điểm: ");
        double score = sc.nextDouble();

        if(score > 10 || score < 0){
            System.out.println("Error");
        } else if (score >= 8) {
            System.out.println("Giỏi");
        }else if (score >= 6) {
            System.out.println("Khá");
        }else {
            System.out.println("Yếu");
        }
    }
}
