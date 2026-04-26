package JavaDate;

import javax.swing.text.DateFormatter;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class reality {
    public static void main(String[] args) {
        /** focus:
         * 1.LocalDateTime.now()
         * 2.format()
         * 3.parse()
         * 4.plusDays()
         * 5.isBefore() / isAfter()
         * 6.toLocalDate()
         */

        //1.LocalDateTime.now() - Lấy thời gian hiện tại
        LocalDateTime now = LocalDateTime.now();
        System.out.println("1.Lấy thời gian hiện tại: "+ now);

        //2.Format (HIỂN THỊ CHO NGƯỜI DÙNG)
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String s = now.format(fmt);
        System.out.println("2.format: "+s);

        //3. Parse (NHẬN INPUT)
        String input = "20/04/2026 10:30";
        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime dt = LocalDateTime.parse(input, fmt1);
        System.out.println("3.Parse: "+ dt);

        //5. So sánh thời gian (LOGIC THỰC TẾ)
        if (dt.isBefore(now)) {
            System.out.println("Quá hạn");
        }
        if (dt.isAfter(now)) {
            System.out.println("Còn hạn");
        }

        //4.plusDays() - Cộng trừ thời gian (deadline)
        LocalDateTime deadline = now.plusDays(7); //đơn hàng hết hạn sau 7 ngày
        LocalDateTime deadline1 = now.plusMinutes(30); //token hết hạn sau 30 phút

        //6.toLocalDate() - Lấy phần ngày
        LocalDate today = LocalDate.now();
        if (now.toLocalDate().equals(today)) {
            System.out.println("Hôm nay");
        }
    }
}
