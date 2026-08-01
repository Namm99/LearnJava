package chapter7.Abstraction;

public class tesst {
    public static void main(String[] args) {
        PaymentMethod momo = new MoMoPay();
        momo.pay();
        PaymentMethod zalo = new ZaloPay();
        zalo.pay();
    }
}
