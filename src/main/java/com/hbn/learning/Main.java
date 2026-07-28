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

		Employee emp = new Employee("Sana","Female",98000);
		

		
      	SessionFactory sessionFactory =	HibernateConfig.getSessionFactory();
	
          Session session = sessionFactory.openSession();

           Transaction transaction = session.beginTransaction();
           
   //        session.persist(emp1);
           
           // Find object based on the Id.
//          Employee employee = session.find(Employee.class, 5);
//          System.out.println(employee);
           
           
//           session.load(emp1, 22);
//           System.out.println(emp1);
           
           
           // Remove Object based on Id.
           
//           Employee employee = session.find(Employee.class, 7);
//           if(employee != null) {
//        	   session.remove(employee);
//           }
           
           
           //HQL
           
           // Get All Object.
           
//         Query query =  session.createQuery("from Employee", Employee.class);
//         List list = query.list();
//         System.out.println(list);
           
           
           // Get records/objects with pagination.
           
//           Query query =  session.createQuery("from Employee", Employee.class);
//           
//           query.setFirstResult(2);
//           query.setMaxResults(5);
//           
//           List list = query.list();
//           System.out.println(list);
           
           
           //Update Object.
           
//           MutationQuery query =  session.createMutationQuery("update Employee set name =:n, salary =:s where id =:i");
//   
//           query.setParameter("n", "Aahan Gour");
//           query.setParameter("s", 87000);
//           query.setParameter("i", 6);
//          
//           query.executeUpdate();
//           
//           transaction.commit();
//           
//           Query query1 = session.createQuery("from Employee", Employee.class);
//           
//           List list =  query1.list();
//           
//           System.out.println(list);
           
           
           // Delete Object.
           
//           MutationQuery query =  session.createMutationQuery("delete from Employee where id =:i");
//           
//           query.setParameter("i", 6);
//           
//           query.executeUpdate();
//           
//           transaction.commit();
//           
//           Query query1 =  session.createQuery("from Employee", Employee.class);
//           
//           List list = query1.list();
//           
//           System.out.println(list);
           
           
           
           // Aggregate Function - sum().
//           Query query =  session.createQuery("select sum(salary) from Employee");
//           
//           List list = query.list();
//         
//           System.out.println(list);
           
           
           // count()
//           Query query =  session.createQuery("select count(id) from Employee");
//           
//           List list = query.list();
//        
//           System.out.println(list);
           
           // max
//           Query query =  session.createQuery("select max(salary) from Employee");        
//           List list = query.list();
//     
//           System.out.println(list);
           
           
           session.persist(emp);
           
           transaction.commit();
	}

}
