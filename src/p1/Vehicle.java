package p1;

class Vehicle {
    Vehicle() {
        System.out.println("Vehicle is run");
    }
}
class Bike extends Vehicle{
    Bike(){
        super();
        System.out.println("Bike is run");
    }

    public static void main(String[] args) {
        Bike a = new Bike();
    }
}

