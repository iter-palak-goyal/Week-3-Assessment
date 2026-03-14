package com.capgemini.java_adv.fw.hibernate_jpa.course_enrollment.main;

import java.time.LocalDate;
import java.util.Scanner;

import com.capgemini.java_adv.fw.hibernate_jpa.course_enrollment.service.CourseService;

public class App {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		CourseService service = new CourseService();

		System.out.println("Enter courseName instructor studentName enrollmentDate(yyyy-mm-dd)");

		String courseName = sc.next();
		String instructor = sc.next();
		String studentName = sc.next();
		String date = sc.next();

		service.addCourse(courseName, instructor, studentName, LocalDate.parse(date));

	}
}