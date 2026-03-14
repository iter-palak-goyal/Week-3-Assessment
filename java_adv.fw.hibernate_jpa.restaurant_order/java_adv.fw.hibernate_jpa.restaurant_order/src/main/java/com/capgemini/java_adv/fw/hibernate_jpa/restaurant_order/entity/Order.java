package com.capgemini.java_adv.fw.hibernate_jpa.restaurant_order.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name="orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String customerName;
    private LocalDate orderDate;

    @OneToMany(mappedBy="order", cascade=CascadeType.ALL)
    private List<Dish> dishes = new ArrayList<>();

    public Order() {}

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public List<Dish> getDishes() {
        return dishes;
    }

    public void addDish(Dish d) {
        dishes.add(d);
        d.setOrder(this);
    }
}