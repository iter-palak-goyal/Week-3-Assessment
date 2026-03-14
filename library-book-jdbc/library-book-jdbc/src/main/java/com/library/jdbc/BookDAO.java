package com.library.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDAO {

    // Soft-coded SQL queries

    private static final String INSERT_BOOK =
            "INSERT INTO book(title, author, price) VALUES (?, ?, ?)";

    private static final String SEARCH_BOOK =
            "SELECT * FROM book WHERE id = ?";

    private static final String UPDATE_PRICE =
            "UPDATE book SET price = ? WHERE id = ?";

    private static final String DELETE_BOOK =
            "DELETE FROM book WHERE id = ?";


    // Add Book
    public void addBook(String title, String author, double price) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(INSERT_BOOK)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setDouble(3, price);

            ps.executeUpdate();

            System.out.println("Book added successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }


    // Search Book
    public void searchBook(int id) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(SEARCH_BOOK)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Price: " + rs.getDouble("price"));

            } else {
                System.out.println("Book not found");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }


    // Update Price
    public void updatePrice(int id, double price) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(UPDATE_PRICE)) {

            ps.setDouble(1, price);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Book price updated successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }


    // Delete Book
    public void deleteBook(int id) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(DELETE_BOOK)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Book deleted successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}