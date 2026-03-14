package com.capgemini.java_adv.fw.hibernate_jpa.restaurant_order.service;

import java.time.LocalDate;
import java.util.List;

import com.capgemini.java_adv.fw.hibernate_jpa.restaurant_order.entity.Dish;
import com.capgemini.java_adv.fw.hibernate_jpa.restaurant_order.entity.Order;

import jakarta.persistence.*;

public class OrderService {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("OrderDB");
	EntityManager em = emf.createEntityManager();

	public void addOrder(String customerName, LocalDate orderDate, String dishName, int quantity, double price) {

		EntityTransaction tx = em.getTransaction();
		tx.begin();

		Order order = new Order();
		order.setCustomerName(customerName);
		order.setOrderDate(orderDate);

		Dish dish = new Dish();
		dish.setDishName(dishName);
		dish.setQuantity(quantity);
		dish.setPrice(price);

		order.addDish(dish);

		em.persist(order);

		tx.commit();

		System.out.println("Order added successfully");

		System.out.println("ID: " + order.getId());
		System.out.println("Customer: " + order.getCustomerName());
		System.out.println("Order Date: " + order.getOrderDate());

		System.out.println("Dishes:");
		System.out.println("  Dish Name: " + dish.getDishName());
		System.out.println("  Quantity: " + dish.getQuantity());
		System.out.println("  Price: " + dish.getPrice());
	}

	public void searchOrder(int id) {

		Order order = em.find(Order.class, id);

		if (order != null) {

			System.out.println("ID: " + order.getId());
			System.out.println("Customer: " + order.getCustomerName());
			System.out.println("Order Date: " + order.getOrderDate());

			System.out.println("Dishes:");

			List<Dish> list = order.getDishes();

			for (Dish d : list) {

				System.out.println("  Dish Name: " + d.getDishName());
				System.out.println("  Quantity: " + d.getQuantity());
				System.out.println("  Price: " + d.getPrice());

			}
		} else {
			System.out.println("Order not found");
		}

	}

	public void updateDishQuantity(int orderId, int dishId, int newQuantity) {

		EntityTransaction tx = em.getTransaction();
		tx.begin();

		Dish dish = em.find(Dish.class, dishId);

		if (dish != null) {

			dish.setQuantity(newQuantity);

			System.out.println("Dish updated successfully");

		}

		tx.commit();
	}

	public void deleteOrder(int id) {

		EntityTransaction tx = em.getTransaction();
		tx.begin();

		Order order = em.find(Order.class, id);

		if (order != null) {

			em.remove(order);

			System.out.println("Order deleted successfully");

		}

		tx.commit();

	}

}