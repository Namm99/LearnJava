package Stream.Find;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class findFirst {

    //findFind: Trả về phần tử đầu tiên trong stream.
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 3, 5, 7, 9);
        Optional<Integer> firstNumber = numbers.stream()
                .findFirst(); // Lấy phần tử đầu tiên trong Stream
        if (firstNumber.isPresent()) {
            System.out.println(firstNumber.get()); // Kết quả: 1
        } else {
            System.out.println("Stream is empty"); // Kết quả: Stream is empty
        }
    }
}
