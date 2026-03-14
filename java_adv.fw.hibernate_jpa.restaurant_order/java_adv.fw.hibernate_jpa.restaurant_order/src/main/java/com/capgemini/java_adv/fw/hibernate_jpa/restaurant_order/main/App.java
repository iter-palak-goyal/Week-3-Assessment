package com.capgemini.java_adv.fw.hibernate_jpa.restaurant_order.main;

import java.time.LocalDate;
import java.util.Scanner;

import com.capgemini.java_adv.fw.hibernate_jpa.restaurant_order.service.OrderService;

public class App {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		OrderService service = new OrderService();

		while (true) {

			System.out.println("\n1. Add Order");
			System.out.println("2. Search Order");
			System.out.println("3. Update Dish Quantity");
			System.out.println("4. Delete Order");
			System.out.println("5. Exit");

			System.out.println("Enter choice:");

			int ch = sc.nextInt();

			switch (ch) {

			case 1:

				System.out.println("Enter customerName orderDate(yyyy-mm-dd) dishName quantity price");

				String name = sc.next();
				String date = sc.next();
				String dish = sc.next();
				int qty = sc.nextInt();
				double price = sc.nextDouble();

				service.addOrder(name, LocalDate.parse(date), dish, qty, price);

				break;

			case 2:

				System.out.println("Enter order id");

				int id = sc.nextInt();

				service.searchOrder(id);

				break;

			case 3:

				System.out.println("Enter orderId dishId newQuantity");

				int oid = sc.nextInt();
				int did = sc.nextInt();
				int newQty = sc.nextInt();

				service.updateDishQuantity(oid, did, newQty);

				break;

			case 4:

				System.out.println("Enter order id");

				int del = sc.nextInt();

				service.deleteOrder(del);

				break;

			case 5:

				System.exit(0);

			}

		}

	}

}