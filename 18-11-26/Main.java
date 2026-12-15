import java.util.*;
import java.util.stream.*;

class Order {

    int orderId;
    String customerName;
    String product;
    String category;
    double amount;
    String status;
    String city;

    Order(int orderId, String customerName, String product,
          String category, double amount, String status, String city) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.city = city;
    }

    public String toString() {
        return "ID: " + orderId +
               ", Customer: " + customerName +
               ", Product: " + product +
               ", Category: " + category +
               ", Amount: " + amount +
               ", Status: " + status +
               ", City: " + city;
    }
}

public class Main {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(1, "Ravi", "Laptop", "Electronics", 50000, "Delivered", "Hyderabad"),
            new Order(2, "Raj", "Mobile", "Electronics", 20000, "Pending", "Vijayawada"),
            new Order(3, "Kiran", "Shoes", "Fashion", 3000, "Delivered", "Hyderabad"),
            new Order(4, "Arjun", "Watch", "Fashion", 5000, "Cancelled", "Chennai"),
            new Order(5, "Sai", "Tablet", "Electronics", 30000, "Delivered", "Vijayawada")
        );

        System.out.println("\nFILTER ORDERS");

        orders.stream()
            .filter(o -> o.amount > 10000 && o.status.equals("Delivered"))
            .forEach(System.out::println);


        System.out.println("\nSORT BY AMOUNT");

        orders.stream()
            .sorted(Comparator.comparingDouble(o -> o.amount))
            .forEach(System.out::println);


        System.out.println("\nHIGHEST ORDER");

        orders.stream()
            .max(Comparator.comparingDouble(o -> o.amount))
            .ifPresent(System.out::println);


        System.out.println("\nLOWEST ORDER");

        orders.stream()
            .min(Comparator.comparingDouble(o -> o.amount))
            .ifPresent(System.out::println);


        System.out.println("\nTOTAL SALES");

        double total = orders.stream()
            .mapToDouble(o -> o.amount)
            .sum();

        System.out.println(total);


        System.out.println("\nTOTAL ORDERS");

        long count = orders.stream()
            .count();

        System.out.println(count);


        System.out.println("\nGROUP BY CATEGORY");

        Map<String, List<Order>> category = orders.stream()
            .collect(Collectors.groupingBy(o -> o.category));

        System.out.println(category);


        System.out.println("\nGROUP BY CITY");

        Map<String, List<Order>> city = orders.stream()
            .collect(Collectors.groupingBy(o -> o.city));

        System.out.println(city);


        System.out.println("\nAVERAGE ORDER AMOUNT");

        double average = orders.stream()
            .mapToDouble(o -> o.amount)
            .average()
            .orElse(0.0);

        System.out.println(average);
    }
}