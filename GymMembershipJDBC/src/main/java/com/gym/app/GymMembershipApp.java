
package com.gym.app;

import java.sql.*;
import java.util.Scanner;

public class GymMembershipApp {

    static final String URL = "jdbc:mysql://localhost:3306/gymdb";
    static final String USER = "root";
    static final String PASSWORD = "Palak.1505";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            // -------- ADD MEMBER --------
            System.out.println("Enter Member Name:");
            String name = sc.next();

            System.out.println("Enter Membership Type (Basic/Standard/Premium):");
            String membershipType = sc.next();

            System.out.println("Enter Membership Fee:");
            double fee = sc.nextDouble();

            if (name.isEmpty() || membershipType.isEmpty() || fee <= 0) {
                System.out.println("Invalid input");
                return;
            }

            if (!(membershipType.equalsIgnoreCase("Basic")
                    || membershipType.equalsIgnoreCase("Standard")
                    || membershipType.equalsIgnoreCase("Premium"))) {

                System.out.println("Invalid membership type");
                return;
            }

            String insertQuery =
                    "INSERT INTO member(name, membershipType, fee) VALUES (?, ?, ?)";

            PreparedStatement psInsert = con.prepareStatement(insertQuery);

            psInsert.setString(1, name);
            psInsert.setString(2, membershipType);
            psInsert.setDouble(3, fee);

            psInsert.executeUpdate();

            System.out.println("Member added successfully");


            // -------- SEARCH MEMBER --------
            System.out.println("\nEnter Member ID to Search:");
            int id = sc.nextInt();

            String searchQuery = "SELECT * FROM member WHERE id = ?";

            PreparedStatement psSearch = con.prepareStatement(searchQuery);
            psSearch.setInt(1, id);

            ResultSet rs = psSearch.executeQuery();

            if (rs.next()) {

                System.out.println("\nID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Membership Type: " + rs.getString("membershipType"));
                System.out.println("Fee: " + rs.getDouble("fee"));

            } else {
                System.out.println("Member not found");
            }


            // -------- UPDATE MEMBERSHIP FEE --------
            System.out.println("\nEnter Member ID to Update Fee:");
            int updateId = sc.nextInt();

            System.out.println("Enter New Fee:");
            double newFee = sc.nextDouble();

            String updateQuery = "UPDATE member SET fee = ? WHERE id = ?";

            PreparedStatement psUpdate = con.prepareStatement(updateQuery);

            psUpdate.setDouble(1, newFee);
            psUpdate.setInt(2, updateId);

            int rows = psUpdate.executeUpdate();

            if (rows > 0) {
                System.out.println("Membership fee updated successfully");
            } else {
                System.out.println("Member ID not found");
            }


            // -------- DELETE MEMBER --------
            System.out.println("\nEnter Member ID to Delete:");
            int deleteId = sc.nextInt();

            String deleteQuery = "DELETE FROM member WHERE id = ?";

            PreparedStatement psDelete = con.prepareStatement(deleteQuery);

            psDelete.setInt(1, deleteId);

            int deleted = psDelete.executeUpdate();

            if (deleted > 0) {
                System.out.println("Member deleted successfully");
            } else {
                System.out.println("Member ID not found");
            }

            con.close();
            sc.close();

        }

        catch (Exception e) {
            e.printStackTrace();
        }

    }
}

