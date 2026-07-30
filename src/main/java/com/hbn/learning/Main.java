package com.hbn.learning;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hbn.learning.entity.Address;
import com.hbn.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {
				
		Address add1 = new Address("Noida", "UP", 201301);
		
		Employee emp = new Employee();
		emp.setName("Zuni");
		emp.setGender("Female");
		emp.setSalary(78000);
		emp.setAddress(add1);
		
		
	         SessionFactory sessionFactory =	HibernateConfig.getSessionFactory();
             Session session =	sessionFactory.openSession();
             Transaction transaction = session.beginTransaction();
             
             
             
             
             
           Employee empp = session.find(Employee.class, 10);
           System.out.println(empp);
             
             
             session.close();
	}

}
