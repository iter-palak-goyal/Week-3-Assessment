package com.capgemini.java_adv.fw.hibernate_jpa.course_enrollment.service;

import java.time.LocalDate;

import com.capgemini.java_adv.fw.hibernate_jpa.course_enrollment.entity.Course;
import com.capgemini.java_adv.fw.hibernate_jpa.course_enrollment.entity.Enrollment;

import jakarta.persistence.*;

public class CourseService {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("CourseDB");
	EntityManager em = emf.createEntityManager();

	public void addCourse(String courseName, String instructor, String studentName, LocalDate date) {

		EntityTransaction tx = em.getTransaction();
		tx.begin();

		Course course = new Course();
		course.setCourseName(courseName);
		course.setInstructor(instructor);

		Enrollment e = new Enrollment();
		e.setStudentName(studentName);
		e.setEnrollmentDate(date);

		course.addEnrollment(e);

		em.persist(course);

		tx.commit();

		System.out.println("Course added successfully");

		System.out.println("ID: " + course.getId());
		System.out.println("Course: " + course.getCourseName());
		System.out.println("Instructor: " + course.getInstructor());

		System.out.println("Enrollments:");
		System.out.println("  Student Name: " + e.getStudentName());
		System.out.println("  Enrollment Date: " + e.getEnrollmentDate());
	}

	public void searchCourse(int id) {

		Course c = em.find(Course.class, id);

		if (c != null) {
			System.out.println("ID: " + c.getId());
			System.out.println("Course: " + c.getCourseName());
			System.out.println("Instructor: " + c.getInstructor());
		}
	}

	public void deleteCourse(int id) {

		EntityTransaction tx = em.getTransaction();
		tx.begin();

		Course c = em.find(Course.class, id);

		if (c != null) {
			em.remove(c);
			System.out.println("Course deleted successfully");
		}

		tx.commit();
	}

}
