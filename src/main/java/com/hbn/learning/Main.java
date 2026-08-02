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
		
	         SessionFactory sessionFactory =	HibernateConfig.getSessionFactory();
             Session session =	sessionFactory.openSession();
             Transaction transaction = session.beginTransaction();
                       
                         
             emp.setName("Zuni");
             emp.setGender("Female");
             emp.setSalary(87000);
             emp.setAddress(add1);
             
//           session.persist(emp);
//           session.persist(add1);
           
//           transaction.commit();
           
           
          Employee employee = session.find(Employee.class, 1);
          System.out.println(employee);
//          System.out.println(employee.getAddress());
	}

}
