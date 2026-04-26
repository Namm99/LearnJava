package TestDot2;

public class App {
    public int action(int a, int b, MyFunction func){
        return func.accept( a, b );
    }

    public static void main(String[] args) {
        App app = new App();

        MyFunction addFunc = Logic::add;
        int r1 = app.action(20,10, addFunc);
        System.out.println("add: "+ r1);

        MyFunction munisFunc = Logic::minus;
        int r2 = app.action(20, 10, munisFunc);
        System.out.println("minus: "+ r2);

        MyFunction maxFunc = Math::max;
        int r3 = app.action(20, 10, maxFunc);
        System.out.println("max: "+ r3);

        MyFunction minFunc = Math::min;
        int r4 = app.action(20, 10, minFunc);
        System.out.println("min: "+ r4);
    }
}
