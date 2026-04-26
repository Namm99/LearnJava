package Stream.Reduce;

import java.util.Arrays;
import java.util.List;

public class testReduce {
    public static void main(String[] args) {

        //reduce(): dùng để gộp nhiều phần tử → thành 1 giá trị duy nhất
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

            //Tổng
        Integer sum = numbers.stream().reduce(0, (a, b) -> a + b);
        System.out.println("sum: "+sum); // 15

            //Tìm max
        Integer max = numbers.stream().reduce(0, (a,b) -> a> b? a: b);
        System.out.println("max: "+ max);

            //Nối chuỗi
        List<String> words = Arrays.asList("Java", "Stream", "API");
        String result = words.stream().reduce("", (a, b) -> a + " " + b);
        System.out.println(result);
    }
}
