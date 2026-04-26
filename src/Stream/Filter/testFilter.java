package Stream.Filter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class testFilter {
    public static void main(String[] args) {
        /**
         * vd1: Lọc số chia hết cho 2
         */
        //Thay vì viết
        List<Integer> listTestNumber = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        for(int x: listTestNumber){
            if(x % 2 == 0){
                System.out.println(x);
            }
        }

        System.out.println("Dùng cách gọn hơn:");

        List<Integer> listNumber = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> filterNumber = listNumber.stream().filter(n ->n%2 ==0).collect(Collectors.toList());
        System.out.println(filterNumber);

        /**
         *vd2: Lọc tên có 4 kí tự
         */
        List<String>listString = Arrays.asList("Nam", "Hà", "Hải", "Long", "Bình", "Minh");
        List<String>filterString = listString.stream().filter(s -> s.length() > 3).collect(Collectors.toList());
        System.out.println(filterString);
        listString.stream().filter(s -> s.length() > 3).forEach(System.out::println);
    }



}


