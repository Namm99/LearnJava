package Stream.Mapping;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class testMapping {
    public static void main(String[] args) {

        //vd1: đếm số của String
        List<String>listName = Arrays.asList("Nam", "Hải", "Hà");
        List<Integer> courtName = listName.stream().map(String::length).collect(Collectors.toList());
        System.out.print(courtName);

        //vd2: lấy phần tử int rồi * 2
        List<Integer>listInt = Arrays.asList(1,2,3,4);
        listInt.stream().map(n -> n *2).forEach(System.out::println);

        //vd3: chuyển chữ thường thành chứ HOA
        List<String>listNameLowCase = Arrays.asList("nam", "hải", "hà");
        listNameLowCase.stream().map(m -> m.toUpperCase()).forEach(System.out::println);
    }
}
