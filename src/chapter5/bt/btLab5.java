package chapter5.bt;

import java.util.ArrayList;
import java.util.Scanner;

public class btLab5 {
    public static void main(String[] args) {
        System.out.println("vd 36");
        Scanner sc = new Scanner(System.in);

        ArrayList<Double> arrNumber = new ArrayList<>();
        while (true){
            System.out.println("Nhap so thuc bat ky: ");
            double input = sc.nextDouble();
            arrNumber.add(input);

            sc.nextLine();//Enter

            System.out.println("Continue? Y or N: ");
            String option = sc.nextLine();
            if(option.equals("N") || option.equals("n")){
                break;
            }
        }
        System.out.println("Check arr: "+ arrNumber);
        double sumArr = 0;
        for(int i =0; i < arrNumber.size(); i++){
            sumArr += arrNumber.get(i);
        }
        System.out.println("Sum arr: "+ sumArr);
    }
}
