package chapter4;

public class test {
    int sum(int a, int b){
        return a+b;
    }

    public static void main(String[] args) {
        test a = new test();
        int i = a.sum(5,4);
        System.out.println("check sum: "+ i);
    }
}
