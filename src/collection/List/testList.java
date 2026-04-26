package collection.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class testList {
    public static void main(String[] args) {
        java.util.List<String> nameStudent = new ArrayList<String>();

        nameStudent.add("Nam0");
        nameStudent.add("Nam1");
        nameStudent.add("Nam2");

        nameStudent.add(1,"Nam");
        System.out.println("Phần tử i = 2: " + nameStudent.get(2));
        for(String x : nameStudent){
            System.out.println(x);
        }
        System.out.println(nameStudent);

        // Chuyển từ Array -> List(List -> Array: toArray() or toArray(new String[0]))
        String[] arr = {"Nam0", "Nam1", "Nam2"};
        System.out.println("arr: " + Arrays.toString(arr));
        List<String> nameList = new ArrayList<>(Arrays.asList(arr));
        for(String y: nameList){
            System.out.println(y);
        }
        System.out.println(nameList);

        //ListIterator thao tác với List để duyệt phần tử
        ListIterator<String> test = nameList.listIterator();
        //Duyệt suôi
        while (test.hasNext()){
            System.out.println(test.next());
        }
        //Duyệt ngược
        while (test.hasPrevious()){
            System.out.println(test.previous());
        }
    }


}
