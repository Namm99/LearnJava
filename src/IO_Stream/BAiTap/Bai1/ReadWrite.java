package IO_Stream.BAiTap.Bai1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class ReadWrite {
    /**
     * Bài 1: Ghi + đọc tên
     *         Nhập 3 tên từ bàn phím
     *         Ghi vào file
     *         Đọc lại và in ra
     */
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);
//
//        //Write
//        BufferedWriter writefile = new BufferedWriter(new FileWriter("src/IO_Stream/BAiTap/Bai1/Savefile1.txt"));
//
//        for(int i = 0; i< 3; i++){
//            System.out.println("Nhập tên: ");
//            String name = sc.nextLine();
//            writefile.write(name);
//            writefile.newLine();
//        }
//        writefile.close();
//
//        //Read
//        BufferedReader readfile = new BufferedReader(new FileReader("src/IO_Stream/BAiTap/Bai1/Savefile1.txt"));
//        String line;
//
//        System.out.println("Đọc file: ");
//        while ((line = readfile.readLine()) != null){
//            System.out.println(line);
//        }
//        readfile.close();
        BufferedWriter writefile = new BufferedWriter(new FileWriter("src/IO_Stream/BAiTap/Bai1/Savefile1.txt"));

        for(int i = 0; i<3; i++){
            System.out.println("Nhập tên: ");
            String name = sc.nextLine();
            writefile.write(name);
            writefile.newLine();
        }
        writefile.close();


        BufferedReader readfile = new BufferedReader(new FileReader("src/IO_Stream/BAiTap/Bai1/Savefile1.txt"));

        String line;
        while ((line = readfile.readLine()) != null){
            System.out.println(line);
        }
        readfile.close();
    }
}
