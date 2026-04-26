package JavaDate;
import java.sql.Date;
import java.time.LocalDate;

public class testDatesql {
    public static void main(String[] args) {

        // Lấy ngày hiện tại
        long millis = System.currentTimeMillis();
        java.sql.Date date = new java.sql.Date(millis);
        System.out.println(date);

        //Sử dụng phương thức valueOf() để chuyển đối chuỗi date thành java.sql.Date(yyyy-MM-dd)
        String str = "2026-04-20";
        Date date1 = Date.valueOf(str);
        System.out.println(date1);

        //từ LocalDate (hiện đại)
        LocalDate localDate = LocalDate.now();
        Date sqlDate = Date.valueOf(localDate);
        System.out.println(sqlDate);



    //Các phương thức quan trọng
        //1.setTime()
        //2. toLocalDate() (rất quan trọng)
        Date date2 = new Date(System.currentTimeMillis());
        System.out.println(date2.toLocalDate());
        //3. toString()
        System.out.println(date2.toString());
        //4.convert từ String sang ngày tháng năm
        Date date3 = Date.valueOf("2026-04-20");


        // giả lập dữ liệu từ user
        String input = "2026-04-20";
        // convert sang sql.Date
        Date date4 = Date.valueOf(input);
        System.out.println("Ngày lưu DB: " + date4);

    }
}
