package Ex06;

import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Product[] products = {
                new Product("Laptop", 1500),
                new Product("Phone", 800),
                new Product("Tablet", 1200)
        };

        Arrays.sort(products, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Double.compare(p1.getPrice(), p2.getPrice());
            }
        });

        System.out.println("Danh sách sắp xếp theo GIÁ tăng dần:");
        for (Product p : products) {
            System.out.println(p);
        }

        Arrays.sort(products,
                (p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName())
        );

        System.out.println("\nDanh sách sắp xếp theo TÊN (A-Z):");
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
