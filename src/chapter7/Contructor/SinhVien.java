package chapter7.Contructor;

public abstract class SinhVien {
    protected String ID;
    protected String name;
    protected double price;
    protected double tax;

    abstract void tinhDiem();

    public SinhVien(String ID, String name, double price, double tax) {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.tax = tax;
    }

    public double getPriceTax(){
        return this.price * this.tax;
    }

    public void info(){
        System.out.println("run info from parent");
    }
}
