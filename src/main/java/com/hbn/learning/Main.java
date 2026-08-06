package com.hbn.learning;


import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hbn.learning.entity.Address;
import com.hbn.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {
				
		Address add1 = new Address("Noida", "UP", 201301);
		Address add2 = new Address("Agra", "UP", 401301);
		Address add3 = new Address("Gurgaon", "HR", 271301);
		
		Employee emp = new Employee();	
		Employee emp2 = new Employee();
		
	         SessionFactory sessionFactory = HibernateConfig.getSessionFactory();
             Session session =	sessionFactory.openSession();
             Transaction transaction = session.beginTransaction();
                       
             List<Address> listOfAdd = new ArrayList<>();
             List<Address> listOfAdd2 = new ArrayList<>();
             listOfAdd.add(add1);
             listOfAdd.add(add2);
            
             
                         
             emp.setName("Suhail");
             emp.setGender("Male");
             emp.setSalary(89000);
             emp.setAddress(listOfAdd);
           
             
             
             
             listOfAdd2.add(add1);
             listOfAdd2.add(add3);
         
             
             
             emp2.setName("Jeff");
             emp2.setGender("Male");
             emp2.setSalary(75000);
             emp2.setAddress(listOfAdd2);
         
                  
             
//            session.persist(emp);
//            session.persist(emp2);
             
//            session.persist(add1);
//            session.persist(add2);
//            session.persist(add3);

           
//           transaction.commit();
           
           
//          Employee employee = session.find(Employee.class, 1);
//          System.out.println(employee);
//          System.out.println(employee.getAddress());
//          
//          
//          Employee employee2 = session.find(Employee.class, 2);
//          System.out.println(employee2);
//          System.out.println(employee2.getAddress());
          
             
           Address address = session.find(Address.class, 2);
           System.out.println(address);
           System.out.println(address);
	}

}
