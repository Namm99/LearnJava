package Phan2_Loop;

import java.util.Scanner;

public class bt7_doWhile {
    /**
     * Bài 7: While + Do-While
     * 💻 Viết menu:
     * 1. Add
     * 2. Show
     * 3. Exit
     * 🔥 Nâng cao:
     * nhập sai vẫn bắt nhập lại (do-while)
     */
    static Scanner sc =new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do{
            System.out.println("1.Thêm");
            System.out.println("2.Hiển thị");
            System.out.println("3.Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();

            if(choice < 1 || choice > 3){
                System.out.println("Vui lòng nhập lại.");
                continue;
            }

            switch (choice){
                case 1:
                    System.out.println("Đã chọn thêm.");
                    break;
                case 2:
                    System.out.println("Đã chọn hiển thị.");
                    break;
                case 3:
                    System.out.println("Đã chọn thoát.");
                    break;
            }
        } while(choice != 3);
    }
}
