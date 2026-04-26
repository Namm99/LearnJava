package Phan3_OOP;

/**
 * Viết class Calculator:
 * add(int a, int b)
 * add(double a, double b)
 */
class Calculator{
    public int add(int a, int b){
        return a + b;
    }

    public double add(double a, double b){
        return a+ b;
    }
}

public class bt13_MethodOverloading {

    public static void main(String[] args) {
        Calculator cal = new Calculator();

        int sum1 = cal.add(1,2);
        double sum2 = cal.add(1.3,1.2);
        System.out.println(sum1);
        System.out.println(sum2);
    }
}
