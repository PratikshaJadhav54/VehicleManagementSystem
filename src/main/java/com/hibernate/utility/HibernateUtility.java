package com.hibernate.utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtility {

	private HibernateUtility()
	{
		
	}
	
	public static SessionFactory sessionfactory;
	
	public static SessionFactory getSessionFactory()
	{
		if(sessionfactory==null)
		{
			sessionfactory=new Configuration()
					.configure("hibernate.cfg.xml")
					.buildSessionFactory();
		}
		return sessionfactory;
	}
}
