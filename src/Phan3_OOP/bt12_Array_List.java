package Phan3_OOP;

/**
 * mảng 5 số → tìm max
 * ArrayList Student → add + print
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class bt12_Array_List {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
         //mảng 5 số → tìm max
            //Cách 1:
//        int arr[] = new int[5];
//
//            for(int i= 0; i < 5; i++){
//                System.out.println("Nhập 5 số nguyên: ");
//                arr[i] = sc.nextInt();
//            }
//
//            int max = arr[0];
//            for (int i = 1; i <arr.length; i++){
//                if(arr[i] > max){
//                    max = arr[i];
//                }
//            }
//            System.out.println("Số lớn nhất là: "+ max);

            //Cách 2
        List<Integer> listInt = new ArrayList<>(5);
        for(int i =0; i < 5; i++){
            System.out.println("Nhập số nguyên ("+ (i+ 1)+ "):");
            listInt.add(sc.nextInt());
        }
        Optional<Integer> maxInt = listInt.stream().max(Integer::compareTo);
        if(maxInt.isPresent()){
            System.out.println("Max "+ maxInt.get());
        } else {
            System.out.println("Err");
        }


        //ArrayList Student → add + print
        List<testStudent> listS = new ArrayList<>();
        System.out.print("Nhập số lượng lưu sv: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i= 0; i < n; i++){
            System.out.println("Nhập sinh viên thứ " + (i + 1));
            System.out.print("Tên: ");
            String name = sc.nextLine();
            System.out.print("Tuổi: ");
            int age = sc.nextInt();
            sc.nextLine();

            testStudent sv = new testStudent(name,age);
            listS.add(sv);
        }

        System.out.println("Danh sách sinh viên:");
        for (testStudent x: listS){
            System.out.println(x);
        }
    }
}
