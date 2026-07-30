package com.hbn.learning;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.hbn.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {
		
	         SessionFactory sessionFactory =	HibernateConfig.getSessionFactory();
             Session session =	sessionFactory.openSession();
             Transaction transaction = session.beginTransaction();
             
             Employee emp1 = new Employee("Aayat","Female",86000,"HCL");
             
             Query<Employee> query = session.createNamedQuery("Employee.findEmployeeById", Employee.class);  
             
             query.setParameter("i", 8);
             
             List<Employee> employees = query.getResultList();
           
             System.out.println(employees);
             
             System.out.println();
             
             Query<Employee> q = session.createNamedQuery("Employee.findEmployeeByGender", Employee.class); 
             
             q.setParameter("g", "Male");
             
             System.out.println(q.list());
             
             
             System.out.println();	
             
             Query<Employee> qry = session.createNamedQuery("Employee.findMaxSalary", Employee.class); 
             
             qry.setParameter("s", 50000);
             
             List<Employee> emps = qry.getResultList();
            
             System.out.println(emps);
             
             session.close();
	}

}
