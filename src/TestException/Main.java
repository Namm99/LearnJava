package TestException;

//custom Exception
class TenTrongKhongException extends RuntimeException{
    public TenTrongKhongException(String mess){
        super(mess);
    }
}

public class Main {
    public static void main(String[] args) {
        String ten = null;
        doDaiTen(ten);
    }

    public static void doDaiTen(String chuoi) throws TenTrongKhongException, NullPointerException{
        if(chuoi == null){
            throw new TenTrongKhongException("Không được null ấy ơi");
        }
        System.out.println("Độ dài chuỗi: "+ chuoi.length());
    }
}
