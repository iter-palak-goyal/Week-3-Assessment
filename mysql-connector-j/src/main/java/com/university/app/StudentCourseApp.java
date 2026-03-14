
package com.university.app;

import java.sql.*;
import java.util.Scanner;

public class StudentCourseApp {

    static final String URL = "jdbc:mysql://localhost:3306/universitydb";
    static final String USER = "root";
    static final String PASSWORD = "Palak.1505";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            // -------- ADD STUDENT --------
            System.out.println("Enter Student Name:");
            String name = sc.next();

            System.out.println("Enter Course:");
            String course = sc.next();

            System.out.println("Enter Semester:");
            int semester = sc.nextInt();

            if(course.isEmpty()){
                System.out.println("Course cannot be empty");
                return;
            }

            String insertQuery =
                    "INSERT INTO student(name, course, semester) VALUES (?, ?, ?)";

            PreparedStatement psInsert = con.prepareStatement(insertQuery);

            psInsert.setString(1, name);
            psInsert.setString(2, course);
            psInsert.setInt(3, semester);

            psInsert.executeUpdate();

            System.out.println("Student added successfully");


            // -------- SEARCH STUDENT --------
            System.out.println("\nEnter Student ID to Search:");
            int id = sc.nextInt();

            String searchQuery = "SELECT * FROM student WHERE id = ?";

            PreparedStatement psSearch = con.prepareStatement(searchQuery);
            psSearch.setInt(1, id);

            ResultSet rs = psSearch.executeQuery();

            if(rs.next()){

                System.out.println("\nID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Semester: " + rs.getInt("semester"));

            } else {
                System.out.println("Student not found");
            }


            // -------- UPDATE COURSE --------
            System.out.println("\nEnter Student ID to Update Course:");
            int updateId = sc.nextInt();

            System.out.println("Enter New Course:");
            String newCourse = sc.next();

            String updateQuery =
                    "UPDATE student SET course = ? WHERE id = ?";

            PreparedStatement psUpdate = con.prepareStatement(updateQuery);

            psUpdate.setString(1, newCourse);
            psUpdate.setInt(2, updateId);

            int rows = psUpdate.executeUpdate();

            if(rows > 0){
                System.out.println("Course updated successfully");
            } else {
                System.out.println("Student ID not found");
            }


            // -------- DELETE STUDENT --------
            System.out.println("\nEnter Student ID to Delete:");
            int deleteId = sc.nextInt();

            String deleteQuery =
                    "DELETE FROM student WHERE id = ?";

            PreparedStatement psDelete = con.prepareStatement(deleteQuery);

            psDelete.setInt(1, deleteId);

            int deleted = psDelete.executeUpdate();

            if(deleted > 0){
                System.out.println("Student deleted successfully");
            } else {
                System.out.println("Student ID not found");
            }

            con.close();
            sc.close();

        }

        catch(Exception e){
            e.printStackTrace();
        }

    }
}


