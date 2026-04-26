package chapter7.Contructor;

public class SinhVienCoKhi extends SinhVien {
    private String skill;

    public SinhVienCoKhi (String skill, String ID, String name, double price, double tax){
        super(ID, name, price, tax);
        this.skill = skill;
    }

    @Override
    void tinhDiem(){
        System.out.println("Tinh diem cho sinh vien Co Khi");
    }
}
