package chapter7.Ove;

class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator cal = new Calculator();

        System.out.println("test1: " + cal.add(1, 2));
        System.out.println("test2: " + cal.add(1, 2, 3));
        System.out.println("test3: " + cal.add(1.5, 2.5));

    }
}
