package model;

import java.time.LocalDate;
import java.util.List;

public class Order {
    private long id;
    private LocalDate orderDate;
    private Customer customer;
    private List<Product> products;

    public Order(long id, LocalDate orderDate, Customer customer, List<Product> products) {
        this.id = id;
        this.orderDate = orderDate;
        this.customer = customer;
        this.products = products;
    }

    public long getId() {
        return id;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    @Override
    public String toString() {
        return "Order " + id + " by " + customer.getName() + " on " + orderDate;
    }
}