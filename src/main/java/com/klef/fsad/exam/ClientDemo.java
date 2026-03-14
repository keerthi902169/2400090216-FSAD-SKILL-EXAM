package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

	public static void main(String[] args) {

		SessionFactory factory = new Configuration()
				.configure("hibernate.cfg.xml")
				.buildSessionFactory();

		Session session1 = factory.openSession();
		Transaction tx1 = session1.beginTransaction();

		Department dept = new Department();
		dept.setName("Computer Science");
		dept.setDescription("Handles CS courses");
		dept.setDate(new Date());
		dept.setStatus("Active");
		dept.setLocation("Block A");

		session1.save(dept);
		tx1.commit();
		session1.close();

		System.out.println("Record Inserted. ID = " + dept.getId());

		Session session2 = factory.openSession();
		Transaction tx2 = session2.beginTransaction();

		Department d = session2.get(Department.class, dept.getId());
		if (d != null) {
			session2.delete(d);
			tx2.commit();
			System.out.println("Record Deleted. ID = " + dept.getId());
		} else {
			System.out.println("Record Not Found.");
		}

		session2.close();
		factory.close();
	}
}
