package IO_Stream;

import java.io.File;

public class testIO {
    public static void main(String[] args) {
        //Kiểm tra file đã tồn tại chưa
//        File f = new File("./src/SaveFile/data.txt");
//
//        if (f.exists()){
//            System.out.println("File đã tồn tại");
//        } else {
//            try{
//                f.createNewFile();
//                System.out.println("File đã được tạo");
//            }catch (Exception e){
//                e.fillInStackTrace();
//            }
//        }
        File f = new File("./src/IO_Stream/SaveFile/data1.txt");
        if(f.exists()){
            System.out.println("File đã tồn tại.");
        } else {
            try{
                f.createNewFile();
                System.out.println("File đã được tạo.");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
