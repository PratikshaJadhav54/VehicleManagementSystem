package com.hibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.entity.Employee;
import com.hibernate.utility.HibernateUtility;

public class UpdateSalary {

	public static void updateSalaryById()
	{
		    SessionFactory factory=HibernateUtility.getSessionFactory();
			
			Session session=factory.openSession();
			
			Transaction transaction=session.beginTransaction();
			
			Employee employee=session.find(Employee.class,1);
			employee.setSalary(40000.00);
			
			System.out.println(employee.toString());
			
			transaction.commit();
			
			session.close();
			
	}
}
