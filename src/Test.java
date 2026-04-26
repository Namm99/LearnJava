import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        int [] clubs = {3,2,5,6,1};
        for(int i =0; i < clubs.length -1; i++){
            for (int j = i + 1; j < clubs.length; j++){
                if(clubs[i] < clubs[j]) {
                    int temp = clubs[i];
                    clubs[i] = clubs[j];
                    clubs[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(clubs));

        List<String> list = new ArrayList<String>();
        list.add("Java");
        list.add("PHP");
        list.add("C++");
        list.add("Python");

        list.forEach((element) -> {
            System.out.println(element);
        });
    }
}
