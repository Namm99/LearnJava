package chapter7.Contructor;

public class vd421 {
    public static void main(String[] args) {
        System.out.println("Run vd42.1");
        SinhVienIT sv1 = new SinhVienIT("Java", "123", "nam", 10, 0.1);
        System.out.println("sv1 check ( id: "+sv1.ID+ " - name: "+ sv1.name+ " )");
        sv1.tinhDiem();
        SinhVienCoKhi sv2 = new SinhVienCoKhi("Machine", "124", "ninh", 20, 0.1);
        System.out.println("sv1 check ( id: "+sv2.ID+ " - name: "+ sv2.name+ " )");
        sv2.tinhDiem();
    }
}
