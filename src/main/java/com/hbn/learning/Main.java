package com.hbn.learning;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hbn.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {

//		Employee emp = new Employee(1,"suhail","Male",89000);
//		Employee emp2 = new Employee(2,"Arsh","Male",98000);
//		Employee emp3 = new Employee(3,"Aayat","Female",78000);
//		Employee emp4 = new Employee(4,"Shifa","Female",88000);
		
//		Configuration cfg = new Configuration().configure();
//		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
//		
//      	SessionFactory sessionFactory =	cfg.buildSessionFactory();
//	
//          Session session = sessionFactory.openSession();
//
//           Transaction transaction = session.beginTransaction();
           
         //  session.persist(emp);
         //  session.persist(emp2);
         //  session.persist(emp3);
//           session.persist(emp4);
//           transaction.commit();
		
		
		
	         SessionFactory sessionFactory =	HibernateConfig.getSessionFactory();
             Session session =	sessionFactory.openSession();
             Transaction transaction = session.beginTransaction();
             
             Employee emp1 = new Employee("Aayat","Female",86000,"HCL");
//             Employee emp2 = new Employee("Arsh Gourr","Male",38000);
//             Employee emp3 = new Employee("Shifa Gourr","Female",68000);
//             Employee emp4 = new Employee("Sana Gourr","Female",98000);
//             Employee emp5 = new Employee("Sohail Gourr","Male",76000);
             
    //         session.persist(emp1);
//             session.persist(emp2);
//             session.persist(emp3);
//             session.persist(emp4);
//             session.persist(emp5);
             
             
//         Employee employee = session.find(Employee.class, 52);
//         System.out.println(employee);
         
         
//         session.load(emp1, 24);
//         System.out.println(emp1);
             
             
             
             transaction.commit();
             
             
    
	}

}
