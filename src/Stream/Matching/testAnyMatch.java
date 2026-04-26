package Stream.Matching;

import java.util.Arrays;
import java.util.List;

public class testAnyMatch {
    public static void main(String[] args) {
        //anyMatch() – Chỉ cần 1 phần tử đúng, gặp đúng phần tử thoả mãn là dừng
        List<Integer> numbers = Arrays.asList(1, 3, 5, 6);
        boolean result = numbers.stream()
                .anyMatch(n -> n % 2 == 0);
        System.out.println(result);

        //allMatch() – Tất cả phải đúng, chỉ 1 phần tử sai là false
        List<Integer> numbers1 = Arrays.asList(2, 4, 6);
        boolean result1 = numbers.stream()
                .allMatch(n -> n % 2 == 0);
        System.out.println(result);

        //noneMatch() – Không có cái nào đúng(Không có phần tử nào thỏa điều kiện?)
        List<Integer> numbers2 = Arrays.asList(1, 3, 5);
        boolean result2 = numbers.stream()
                .noneMatch(n -> n % 2 == 0);
        System.out.println(result);
    }
}
