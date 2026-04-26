package chapter10.vd61;

public class vd61 extends Thread{
    public void run(){
        System.out.println(" start thread");
        long sum = 0L;
        for (long i = 0L; i < 10000000000L; i++) {
            sum += i;
        }
        System.out.println(" end thread");
    }

    public static void main(String[] args) {
        (new vd61()).start();
        int MAX = 2;
        for (int i = 0; i < MAX; i++) {
            (new vd61()).start();
        }
        System.out.println("finish");
    }
}
