package p3;

import javax.naming.AuthenticationException;

public class testThrow {
    static void validateAge(int age){
        try{
            if(age < 18){
                throw new ArithmeticException("not validate");
            }else {
                System.out.println("Welcome");
            }
        }catch (ArithmeticException ex){
            System.out.println(ex.getMessage());
        }
    }

    public static void main(String[] args) {
        validateAge(13);
    }
}
