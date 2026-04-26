package chapter7.Inheritance;

public class Car extends Vehice {
    private String modelName = "Mustang";

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.honk();
        System.out.println(myCar.modelName+" "+ myCar.brand );
    }
}
