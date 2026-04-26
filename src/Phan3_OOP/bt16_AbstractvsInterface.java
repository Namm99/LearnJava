package Phan3_OOP;

/**
 * Abstract vs Interface
 * abstract class Animal
 * interface Flyable
 */

//Abstract class
abstract class Anime{
    protected String name;

    public Anime(String name) {
        this.name = name;
    }

    // abstract method (không có body)
    abstract void makeSound();
    // method bình thường
    public void showName(){
        System.out.println("Name: "+ name);
    }
}

//Interface
interface Flyable{
    void fly();
}

class Bird extends Anime implements Flyable{
    public Bird(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println("chip chip");
    }

    @Override
    public void fly() {
        System.out.println("Flying");
    }
}

public class bt16_AbstractvsInterface {
    public static void main(String[] args) {
        Bird b = new Bird("Chim sẻ");
        b.showName();
        b.makeSound();
        b.fly();
    }
}
