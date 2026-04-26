package Stream.Mapping;

import java.util.Arrays;
import java.util.List;

class Product{
    public int id;
    public String name;
    public double price;

    public Product(int id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + price;
    }
}
public class testMappingObj {
    public static void main(String[] args) {
        List<Product>listProduct = Arrays.asList(
                new Product(1, "pc1", 200.00),
                new Product(2, "pc2", 600.00),
                new Product(3, "pc3", 400.00),
                new Product(4, "pc4", 700.00)
                );

        listProduct
                .stream()
                .filter(product -> product.price > 500.00)
                .map(nameProduct -> nameProduct.name)
                .forEach(System.out::println);
    }
}
