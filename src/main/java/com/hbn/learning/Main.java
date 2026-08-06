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
		Address add4 = new Address("Mumbai", "MH", 911301);
		
		Employee emp = new Employee();	
		
	         SessionFactory sessionFactory = HibernateConfig.getSessionFactory();
             Session session =	sessionFactory.openSession();
             Transaction transaction = session.beginTransaction();
                       
             List<Address> listOfAdd = new ArrayList<>();
             listOfAdd.add(add1);
             listOfAdd.add(add2);
             listOfAdd.add(add3);
             listOfAdd.add(add4);
                         
             emp.setName("Suhail");
             emp.setGender("Male");
             emp.setSalary(89000);
             emp.setAddress(listOfAdd);
             
             add1.setEmployee(emp);
             add2.setEmployee(emp);
             add3.setEmployee(emp);
             add4.setEmployee(emp);
           
             
//            session.persist(emp);
//            session.persist(add1);
//            session.persist(add2);
//            session.persist(add3);
//            session.persist(add4);
           
//           transaction.commit();
           
           
          Employee employee = session.find(Employee.class, 1);
          System.out.println(employee);
          System.out.println(employee.getAddress());
          
          
        Address address = session.find(Address.class, 4);
        System.out.println(address);
        System.out.println(address.getEmployee());
	}

}
