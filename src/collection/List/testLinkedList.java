package collection.List;

import java.util.LinkedList;

public class testLinkedList {
    public static void main(String[] args) {
        //Khởi tạo
        LinkedList<String> list = new LinkedList<>();

        //Thêm phần tử
        list.add("Java");
        list.add(1, "C++");

        list.addFirst("A");   // đầu
        list.addLast("Z");    // cuối

        //Lấy
        list.get(0);
        list.getFirst();
        list.getLast();

        //Sửa
        list.set(1, "Python");

        //Xoá
        list.remove(0);
        list.remove("Java");
        list.removeFirst();
        list.removeLast();
        list.clear();

        //Tìm
        list.contains("Java"); //T or F
        list.indexOf("Java"); // Tìm element đầu tiên có thì 0(ngược lại là -1)
        list.lastIndexOf("Java"); // Tìm cuối

        //listA.addAll(listB);    // gộp
        //listA.retainAll(listB); // giữ phần chung
        //listA.removeAll(listB); // xóa phần chung


//        Duyệt LinkedList

//        for-each (dễ nhất)
//        for(String s : list){
//            System.out.println(s);
//        }

//        terator
//        Iterator<String> it = list.iterator();
//        while(it.hasNext()){
//            System.out.println(it.next());
//        }

//        ListIterator (2 chiều)
//        ListIterator<String> it = list.listIterator();


//        Chuyển sang mảng
//        Object[] arr = list.toArray();
    }
}
