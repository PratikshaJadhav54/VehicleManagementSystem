package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.entity.Employee;
import com.hibernate.utility.HibernateUtility;

public class AddNewEmployee {

	public static void  setNewEmployee()
	{
		Employee employee=new Employee();
		employee.setId(1);
		employee.setName("Shrushti");
		employee.setDesignation("Pune");
		employee.setSalary(12000);
		employee.setDepartment("Testing");  
		
        SessionFactory factory=HibernateUtility.getSessionFactory();
		
		Session session=factory.openSession();
		
		Transaction transaction=session.beginTransaction();
		
		session.persist(employee);
		System.out.println(employee.toString());
		
		transaction.commit();
		
		session.close();
		
	}
}
