package Phan2_Loop;

public class bt8_BreakContinue {
    public static void main(String[] args) {
        System.out.println("Break");
        for(int i =0; i<10;i++){
            if(i == 5){
                break; //dừng ở số 5
            }
            System.out.println(i);
        }
        System.out.println("Continue");
        for(int x =0; x<10;x++){
            if(x == 5){
                continue; //Bỏ số 5 và chạy tiếp
            }
            System.out.println(x);
        }
    }
}
