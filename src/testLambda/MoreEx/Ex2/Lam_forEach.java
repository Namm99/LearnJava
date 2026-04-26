package testLambda.MoreEx.Ex2;

import java.util.ArrayList;
import java.util.List;

public class Lam_forEach {
    public static void main(String[] args) {
        List<String> listName = new ArrayList<>();
        listName.add("Nam0");
        listName.add("Nam1");
        listName.add("Nam2");
        listName.add("Nam3");

        listName.forEach(name -> System.out.println(name));
    }
}
