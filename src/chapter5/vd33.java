package chapter5;

import java.util.ArrayList;

public class vd33 {
    public static void main(String[] args) {
        int a =10;
        ArrayList<String> a1 = new ArrayList<String>();
        a1.add("nam1");
        a1.add("nam2");
        a1.add("nam3");
        a1.add("nam4");
        System.out.println(a1 + " "+a1.size() );
        System.out.println(a1 + " "+a1.get(1) );
        a1.remove(1);
        System.out.println(a1 + " "+a1.get(1) );

    }
}
