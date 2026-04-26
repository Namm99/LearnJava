package Phan2_Loop;

import java.util.Scanner;

public class bt5_SwitchCase {
    /**
     * Switch-case
     * 💻 Nhập số 1–7:
     * in ra thứ trong tuần
     * 🔥 Nâng cao:
     * nhập 1–12 → in mùa (xuân/hạ/thu/đông)
     */

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Nhập 1-7: ");
        int day = sc.nextInt();

        switch (day){
            case 1:
                System.out.println("Thứ 2");
                break;
            case 2:
                System.out.println("Thứ 3");
                break;
            case 3:
                System.out.println("Thứ 4");
                break;
            case 4:
                System.out.println("Thứ 5");
                break;
            case 5:
                System.out.println("Thứ 6");
                break;
            case 6:
                System.out.println("Thứ 7");
                break;
            case 7:
                System.out.println("Chủ nhật");
                break;
            default:
                System.out.println("Error");
        }

        System.out.println("Nhập tháng (12): ");
        int month = sc.nextInt();

        switch (month){
            case 1,2,12:
                System.out.println("Đông");
                break;
            case 3,4,5:
                System.out.println("Xuân");
                break;
            case 6,7,8:
                System.out.println("Hạ");
                break;
            case 9,10,11:
                System.out.println("Thu");
                break;
            default:
                System.out.println("Error");
        }
    }
}
