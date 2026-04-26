package collection.Map;

import java.util.HashMap;
import java.util.Map;

public class testHashMap {
    //HashMap lưu trữ dữ liệu dưới dạng cặp key và value.
    //Nó chứa các key duy nhất.
    //Nó có thể có 1 key là null và nhiều giá trị null.
    //Nó duy trì các phần tử KHÔNG theo thứ tự.

    public static void main(String[] args) {
        HashMap<Integer, String> testHashMap = new HashMap<>();

        //Thêm element
        testHashMap.put(0,"Nam");
        testHashMap.put(1,"Java");
        testHashMap.put(2,"PHP");

        //Lấy element
        testHashMap.get(2);

        //Dùng Map.Entry để Duyệt map
        for (Map.Entry<Integer, String> entry : testHashMap.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }

        //xoá element
        testHashMap.remove(1);
        testHashMap.clear();
    }
}
