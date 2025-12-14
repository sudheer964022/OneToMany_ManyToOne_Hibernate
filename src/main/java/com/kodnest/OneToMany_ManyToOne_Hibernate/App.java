package com.kodnest.OneToMany_ManyToOne_Hibernate;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * OneToMany_ManyToOne Annotation_Hibernate
 *
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Details:--> Name, Phone, Email");
		Student student = new Student(sc.next(), sc.next(), sc.next());

		Courses c1 = new Courses("Java");
		Courses c2 = new Courses("Sql");
		Courses c3 = new Courses("Dsa");

		c1.setStudent_id(student);
		c2.setStudent_id(student);
		List<Courses> courses = new ArrayList<Courses>();

		courses.add(c1);
		courses.add(c2);
		courses.add(c3);
		student.setCourses(courses);

		SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		session.persist(student);
		System.out.println("Successfully Assigned");

		transaction.commit();
		session.close();
		sessionFactory.close();
		sc.close();
	}
}
