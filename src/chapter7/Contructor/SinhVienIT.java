package chapter7.Contructor;

public class SinhVienIT extends SinhVien {
    private String language;

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public SinhVienIT(String language, String ID, String name, double price, double tax){
        super(ID, name, price, tax);
        this.language = language;
    }

    public void getMoney(){
        System.out.println("Sinh vien IT");
        super.info();
    }
    @Override
    void tinhDiem(){
        System.out.println("Tinh diem cho sinh vien IT");
    }
}
