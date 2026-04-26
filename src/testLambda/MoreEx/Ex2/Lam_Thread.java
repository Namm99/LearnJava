package testLambda.MoreEx.Ex2;

public class Lam_Thread {
    public static void main(String[] args) {

        //Không sài Lambda
        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Runing 1...");
            }
        };
        Thread t1 = new Thread(r1);
        t1.start();

        // Sài Lambda
        Runnable r2 = () -> System.out.println("Runing 2...");
        Thread t2 = new Thread(r2);
        t2.start();
        Runnable r3 = () -> System.out.println("Runing 3...");
        Thread t3 = new Thread(r3);
        t3.start();
    }
}
