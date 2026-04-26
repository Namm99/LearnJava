package testLambda.MoreEx.Ex2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

class Product{
    int id;
    String name;
    float price;

    public Product(int id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

public class Lam_Comparator {
    public static void main(String[] args) {
        List<Product> list = new ArrayList<>();

        list.add(new Product(1, "Tivi", 500f));
        list.add(new Product(2, "Ghế", 200f));
        list.add(new Product(3, "Bàn", 700f));
        list.add(new Product(1, "Samsung A8", 17000f));
        list.add(new Product(3, "Iphone 8X", 65000f));
        list.add(new Product(2, "Sony Xperia X8", 25000f));
        list.add(new Product(4, "Nokia L7", 15000f));
        list.add(new Product(5, "Redmi Note 7", 26000f));
        list.add(new Product(6, "Lenevo Vibe", 19000f));


        System.out.println("Sắp xếp theo tên: ");
        // cai dat bieu thuc lambda
        Collections.sort(list, (p1,p2) -> {
            return p1.name.compareTo(p2.name);
        });
        for(Product p: list) {
            System.out.println(p.id + " " + p.name + " " + p.price);
        }
        // sử dụng biểu thức lambda để filter data
        System.out.println("Lọc sp > 20000: ");
        Stream<Product> filtered_data = list.stream().filter(pr -> pr.price> 20000);
        filtered_data.forEach(pr1 -> System.out.println(pr1.id + " " + pr1.name + " " + pr1.price));
    }
}
