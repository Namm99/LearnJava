package testLambda;

public class Main {
    public static void main(String[] args) {

        // After having lambda
        Animal cat1 = new Cat();
        cat1.speak();

        // Before having lambda
        Animal cat2 =() -> {
            System.out.println("meo meo");
        };
        //or
        Animal cat3 =() -> System.out.println("meo meo");
        cat2.speak();
        cat3.speak();
    }
    /**
     * Trong ví dụ trên khi ta tạo cat1 ta phải thông qua 1class tên Cat.class
     *
     * Nhưng nếu ta chỉ cần dùng 1 method thì lambda sẽ hỗ trợ ta làm điều đó
     * mà không cần tạo thêm 1 class nữa
     */
}