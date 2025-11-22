package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.entity.Employee;
import com.hibernate.utility.HibernateUtility;

public class DeleteEmployeeById {

	public static void deleteData()
	{
		    SessionFactory factory=HibernateUtility.getSessionFactory();
			
			Session session=factory.openSession();
			
			Transaction transaction=session.beginTransaction();
			
			Employee employee=session.find(Employee.class, 2);
			
			session.remove(employee);
			
			transaction.commit();
			
			session.close();
			
	}
}
