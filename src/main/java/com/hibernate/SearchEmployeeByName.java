package com.hibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.entity.Employee;
import com.hibernate.utility.HibernateUtility;

public class SearchEmployeeByName {

	public static void SearchEmployeeByName()
	{
		    SessionFactory factory=HibernateUtility.getSessionFactory();
			
			Session session=factory.openSession();
			
			Transaction transaction=session.beginTransaction();
			
			String sql="select * from employee where name=:nm";
			
			Employee employee=(Employee)session.createNativeQuery(sql,Employee.class).setParameter("nm","Shrushti").uniqueResult();
			
			System.out.println(employee);
			transaction.commit();
			
			session.close();
			
			
			
	}
}
