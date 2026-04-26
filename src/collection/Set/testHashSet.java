package collection.Set;

import java.util.*;

public class testHashSet {
    public static void main(String[] args) {
        Set<String> setName = new HashSet<>();
        Set<String> copyName = new HashSet<>();

        //add(nếu trùng sẽ bỏ qua)
        setName.add("Java");
        setName.add("Python");
        setName.add("Java");
        setName.add("PHP");

        //Tìm kiếm
        System.out.println("Tìm kiếm Python: "+setName.contains("Python") );

        //Copy set
        copyName.addAll(setName);

        //Duyệt set
        for(String name : copyName){
            System.out.println(name);
        }
        Iterator<String> name1 = copyName.iterator();
        while (name1.hasNext()){
            System.out.println((String) name1.next());
        }

        //Xoá: set.clear()
        // Độ dài/kích thước: set.size()


        // Set -> List
        List<String> listName = new ArrayList<>();
        listName.addAll(setName);
        System.out.print(listName);
    }
}
