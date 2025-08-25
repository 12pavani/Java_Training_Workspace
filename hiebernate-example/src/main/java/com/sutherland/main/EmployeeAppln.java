package com.sutherland.main;


import org.hibernate.cfg.Configuration;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.sutherland.entity.Employee;

public class EmployeeAppln {

	public static void main(String[] args) {
		Configuration config = new Configuration();
		config.configure("hibernate.cfg.xml");
		SessionFactory factory = config.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tran = session.beginTransaction();
		
		Employee empl = new Employee();
		empl.setEmpId(1234);
		empl.setEmpName("Mike");
		empl.setSalary(750000);
		
		session.save(empl);
		tran.commit();
		session.close();
		factory.close();
		
	}

}
