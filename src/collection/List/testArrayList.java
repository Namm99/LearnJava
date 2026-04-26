package collection.List;

import java.util.*;

public class testArrayList {
    public static void main(String[] args) {
        List<String> arrList = new ArrayList<>();

        //add(Thêm)
        arrList.add("Nam0");
        arrList.add(1, "Nam1");
        arrList.add("Nam2");

        //get(Lấy)
        arrList.get(0);

        //set(sửa)
        arrList.set(0, "nam00");

        //xoá
        arrList.remove(0);
        arrList.remove("Nam1");
        //arrList.clear();

        System.out.print(arrList);
        arrList.forEach(i -> {
            System.out.println(i + "");
        });






        //method với 2 ArrayList
        List<String> listA = new ArrayList<>();
        listA.add("A");
        listA.add("B");
        listA.add("C");
        List<String> listB = new ArrayList<>();
        listB.add("A");
        listB.add("D");
        listB.add("E");

        //Gộp 2 mảng
        listA.addAll(listB);
        System.out.println(listA);

        //Lấy phần chung
        List<String> listC = new ArrayList<>(Arrays.asList("A", "B", "C"));
        List<String> listD = new ArrayList<>(Arrays.asList("A", "D", "E"));
        listC.retainAll(listD);
        System.out.println(listC);




        //Duyệt ArrayList

//        //Cách 1: for-each (hay dùng nhất)
//        for(String s : list){
//            System.out.println(s);
//        }
//
//        //Cách 2: for thường
//        for(int i = 0; i < list.size(); i++){
//            System.out.println(list.get(i));
//        }

        //Cách 3: Iterator
//        Iterator<String> it = list.iterator();
//        while(it.hasNext()){
//            System.out.println(it.next());
//        }

        //Cách 4: ListIterator (xịn hơn)
        //ListIterator<String> it = list.listIterator();



        //Chuyển đổi
        //List → Array
        //Object[] arr = list.toArray();
        //Array → List
        //List<String> list = new ArrayList<>(Arrays.asList(arr));

    }
}
