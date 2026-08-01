package chapter7.Abstraction;

public class MoMoPay implements PaymentMethod{

    @Override
    public void pay(){
        System.out.println("Thanh toán bằng Momo");
    }
}
