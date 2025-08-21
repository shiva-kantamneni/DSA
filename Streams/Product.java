package Streams;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


class Product {
    String name;
    String category;
    double price;
    int quantity;

    Product(String name, String category, double price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }
    public static void main(String[] args) {
        List<Product> products = List.of(
    new Product("Laptop", "Electronics", 75000, 10),
    new Product("Smartphone", "Electronics", 50000, 25),
    new Product("Desk Chair", "Furniture", 7000, 15),
    new Product("Notebook", "Stationery", 50, 500),
    new Product("Pen", "Stationery", 10, 1000),
    new Product("Monitor", "Electronics", 15000, 8),
    new Product("Bookshelf", "Furniture", 4500, 5),
    new Product("Tablet", "Electronics", 30000, 20),
    new Product("Pencil", "Stationery", 5, 800),
    new Product("Office Desk", "Furniture", 9000, 4)
);
        List<String> lowePro=products.stream().map(pro->pro.name.toLowerCase()).collect(Collectors.toList());
        System.out.println(lowePro);

        double totalPrice=products.stream().map(p ->p.price*p.quantity).reduce(0.0, Double::sum);
        System.out.println(totalPrice);

        Map<String, List<Product>> byCategory = products.stream()
    .collect(Collectors.groupingBy(p -> p.category));
    System.out.println(byCategory.toString());


    }
}
