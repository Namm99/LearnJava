package chapter7.Ove;

class Animal {
    public void sound() {
        System.out.println("Động vật phát ra âm thanh");
    }
}

class Dog extends Animal {

    @Override
    public void sound() {
        System.out.println("Gâu gâu");
    }



    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();
    }
}
