package chapter7.Abstraction;

public class ZaloPay implements PaymentMethod{

    @Override
    public void pay(){
        System.out.println("Thanh toán bằng Zalo");
    }
}
