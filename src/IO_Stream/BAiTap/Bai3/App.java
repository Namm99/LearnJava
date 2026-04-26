package IO_Stream.BAiTap.Bai3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static IO_Stream.BAiTap.Bai3.Logic.*;

public class App {
    static List<Student> listS = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception{
        loadFile(); // đọc file khi chạy
        while (true){
            System.out.println("1. Thêm SV");
            System.out.println("2. Hiển thị");
            System.out.println("3. Lưu file");
            System.out.println("0. Thoát");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    addStudent();
                    break;
                case 2:
                    showStudent();
                    break;
                case 3:
                    saveFile();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Số không hợp lệ!!!");
            }
        }
    }
}
