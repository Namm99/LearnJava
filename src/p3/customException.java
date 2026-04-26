package p3;

//Tạo Exception tuỳ chỉnh
class SoDuKhongDuException extends Exception{
    public SoDuKhongDuException(String message) {
        super(message);
    }
}


class TaiKhoan{
    private double SoDu;

    public TaiKhoan(double soDu) {
        SoDu = soDu;
    }

    public void Ruttien(double soTien) throws SoDuKhongDuException,Exception{
        if(soTien > SoDu){
            throw new SoDuKhongDuException("Số dư không đủ để rút");
        }
        if(soTien < 0){
            throw new Exception("Số tiền rút không được âm");
        }
        SoDu = SoDu - soTien;
    }

    public double getSoDu(){
        return SoDu;
    }
}

public class customException {
    public static void main(String[] args) {
        TaiKhoan test = new TaiKhoan(500.0);
        try{
            test.Ruttien(600.0);
            System.out.println("Rút tiền thành công");
        }
        catch (SoDuKhongDuException msg){
            System.out.println(msg.getMessage());
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println(test.getSoDu());
    }
}
