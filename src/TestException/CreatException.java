package TestException;
class SoDuKhongDuException extends Exception{
    public SoDuKhongDuException(String message) {
        super(message);
    }
}


class TaiKhoan{
    private double SoDu;

    public TaiKhoan(double soDu) {
        this.SoDu = soDu;
    }

    public void rutTien(double SoTien) throws Exception, SoDuKhongDuException{
        if(SoTien > SoDu){
            throw new SoDuKhongDuException("Số tiền rút không được lớn hơn số dư");
        }
        if(SoTien < 0){
            throw new Exception("Số tiền rút không được âm");
        }
        SoDu = SoDu - SoTien;
    }

    public double getSoDu() {
        return SoDu;
    }
}

public class CreatException {
    public static void main(String[] args) {
        TaiKhoan TKnam = new TaiKhoan(100.0);
        try {
            TKnam.rutTien(200.0);
            System.out.println("Rút tiền thành công");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println(TKnam.getSoDu());
    }
}
