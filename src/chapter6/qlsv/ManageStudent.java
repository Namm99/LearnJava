package chapter6.qlsv;

import java.util.ArrayList;

public class ManageStudent {
    public static void main(String[] args) {
        Student st1 = new Student(01, "tran nam");
        Student st2 = new Student(02, "nguyen minh");
        Student st3 = new Student(03, "phan tung");
        Student st4 = new Student(04, "nguyen quan");
        Student st5 = new Student(05, "nguyen thanh");

        ArrayList<Student> arrStudent = new ArrayList<>();
        arrStudent.add(st1);
        arrStudent.add(st2);
        arrStudent.add(st3);
        arrStudent.add(st4);
        arrStudent.add(st5);
        System.out.println("check arr: "+ arrStudent);

        for(int i =0; i< arrStudent.size(); i++){
            if(arrStudent.get(i).getName().startsWith("nguyen")){
                System.out.println("start with \"nguyen\""+ arrStudent.get(i));
            }
        }
    }
}
