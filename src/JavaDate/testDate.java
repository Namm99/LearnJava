package JavaDate;
import java.util.Date;

/**
 * System.currentTimeMillis() = số mili giây từ 1/1/1970
 *
 * java.util.Date	ngày + giờ
 * java.sql.Date	chỉ ngày
 */

public class testDate {
    public static void main(String[] args) {
    //Lấy giờ ngày tháng năm hiện tại
        //Cách 1:
        Date date1 = new Date();
        System.out.println(date1);
        //Cách 2: Dùng miliseconds
        long miliSeconds = System.currentTimeMillis();
        Date date2 = new Date(miliSeconds);
        System.out.println(date2);


    //Các phương thức quan trọng:
        Date d1 = new Date();
        Date d2 = new Date(System.currentTimeMillis() - 10000);

        //1.after() - kiểm tra sau
        System.out.println(d1.after(d2)); // true (d1 có sau d2 hay không)

        //2.before() - kiểm tra trước
        System.out.println(d2.before(d1)); // true

        //3.compareTo() – so sánh
        System.out.println(d1.compareTo(d2));

        //4.getTime() – lấy milliseconds
        Date date = new Date();
        System.out.println(date.getTime());

        //5.setTime() – thay đổi thời gian
        Date date3 = new Date();
        date3.setTime(0);
        System.out.println(date3);

        //6.toString() – chuyển thành chuỗi
        Date date4 = new Date();
        System.out.println(date4.toString());
    }
}