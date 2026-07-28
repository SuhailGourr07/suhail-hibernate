package com.hbn.learning;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.hbn.learning.entity.Employee;

public class Main {

	public static void main(String[] args) {

		Employee emp = new Employee(9,"Sohail","Male",76000);
		

		
      	SessionFactory sessionFactory =	HibernateConfig.getSessionFactory();
	
          Session session = sessionFactory.openSession();

           Transaction transaction = session.beginTransaction();
           
           
           session.persist(emp);
           
           transaction.commit();
	}

}
