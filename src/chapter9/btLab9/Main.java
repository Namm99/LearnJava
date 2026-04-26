package chapter9.btLab9;

import java.util.Scanner;

public class Main {
    //nhap mavs
    public static int nhapMasv(Scanner sc){
        int result;
        while (true){
            System.out.println("Nhập mã sinh viên: ");
            try {
                result = sc.nextInt();
                sc.nextLine(); // xóa Enter
                break;
            } catch (Exception e) {
                System.out.println("Nhập mã sinh viên không đúng (Nhập số)");
                sc.nextLine();
            }
        }
        return result;
    }

    //nhap hotenSv
    public static String nhapHoten(Scanner sc){
        String result;
        while (true){
            System.out.println("Nhập tên sinh viên: ");
            result = sc.nextLine();
            if(!result.matches("[a-zA-Z\\s]+")){
                System.out.println("Nhập tên sinh viên không hợp lệ!");
            } else {
                break;
            }
        }
        return result;
    }

    //nhapDiem
    public static double nhapDiem(Scanner sc){
        double result;
        while (true){
            System.out.println("Nhập điểm sinh viên: ");
            try {
                result = sc.nextDouble();
                sc.nextLine(); // xóa Enter
                break;
            } catch (Exception e) {
                System.out.println("Nhập điểm sinh viên không hợp lệ!");
                sc.nextLine();
            }
        }
        return result;
    }

    //nhapAge
    public static int nhapAge(Scanner sc){
        int result;
        while (true){
            System.out.println("Nhập tuổi sinh viên: ");
            try{
                result = sc.nextInt();
                sc.nextLine(); // xóa Enter
                break;
            } catch (Exception e) {
                System.out.println("Nhập tuổi sinh viên không hợp lệ! ");
                sc.nextLine();
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Run vd56");
        try(Scanner sc = new Scanner(System.in)){
            int masv = nhapMasv(sc);
            String hoten = nhapHoten(sc);
            double diem = nhapDiem(sc);
            int age = nhapAge(sc);
            SinhVien sv = new SinhVien(masv,hoten, diem, age);
            System.out.println("Sinh viên:"+ sv);
        }
    }
}
