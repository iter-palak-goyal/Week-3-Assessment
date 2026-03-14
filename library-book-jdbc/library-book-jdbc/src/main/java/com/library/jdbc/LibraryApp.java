package com.library.jdbc;

import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAO();

        while(true) {

            System.out.println("\n1 Add Book");
            System.out.println("2 Search Book");
            System.out.println("3 Update Price");
            System.out.println("4 Delete Book");
            System.out.println("5 Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    sc.nextLine();

                    System.out.print("Enter title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    dao.addBook(title,author,price);
                    break;

                case 2:

                    System.out.print("Enter book id: ");
                    int id = sc.nextInt();

                    dao.searchBook(id);
                    break;

                case 3:

                    System.out.print("Enter id: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter new price: ");
                    double newPrice = sc.nextDouble();

                    dao.updatePrice(uid,newPrice);
                    break;

                case 4:

                    System.out.print("Enter id: ");
                    int did = sc.nextInt();

                    dao.deleteBook(did);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");

            }
        }
    }
}