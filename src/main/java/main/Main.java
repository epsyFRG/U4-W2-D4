package main;

import model.Customer;
import model.Order;
import model.Product;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // dati
        Customer c1 = new Customer(1, "Emi", 1);
        Customer c2 = new Customer(2, "Alex", 2);

        Product p1 = new Product(1, "Mouse", "Electronics", 25.0);
        Product p2 = new Product(2, "Keyboard", "Electronics", 55.0);
        Product p3 = new Product(3, "Book", "Books", 15.0);

        Order o1 = new Order(1, LocalDate.now(), c1, Arrays.asList(p1, p2));
        Order o2 = new Order(2, LocalDate.now(), c1, Arrays.asList(p3));
        Order o3 = new Order(3, LocalDate.now(), c2, Arrays.asList(p2, p3));

        List<Order> orders = Arrays.asList(o1, o2, o3);
        List<Product> products = Arrays.asList(p1, p2, p3);

        // es1
        Map<Customer, List<Order>> ordiniPerCliente = orders.stream()
                .collect(Collectors.groupingBy(o -> o.getCustomer()));

        System.out.println("es1");
        ordiniPerCliente.forEach((cust, ords) -> System.out.println(cust + " -> " + ords));

        // es2
        Map<Customer, Double> totalePerCliente = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.getCustomer(),
                        Collectors.summingDouble(o -> o.getProducts().stream().mapToDouble(p -> p.getPrice()).sum())
                ));

        System.out.println("\nes2");
        totalePerCliente.forEach((cust, total) -> System.out.println(cust + " -> " + total));

        // es3
        List<Product> prodottoCostoso = products.stream()
                .sorted((a, b) -> Double.compare(b.getPrice(), a.getPrice())) // ordine decrescente
                .limit(1)
                .collect(Collectors.toList());

        System.out.println("\nes3");
        prodottoCostoso.forEach(System.out::println);

        // es4
        double mediaOrdini = orders.stream()
                .collect(Collectors.averagingDouble(
                        o -> o.getProducts().stream().mapToDouble(p -> p.getPrice()).sum()
                ));

        System.out.println("\nes4");
        System.out.println(mediaOrdini);

        // es5
        Map<String, Double> totalePerCategoria = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getCategory(),
                        Collectors.summingDouble(p -> p.getPrice())
                ));

        System.out.println("\nes5");
        totalePerCategoria.forEach((cat, tot) -> System.out.println(cat + " -> " + tot));
    }
}
