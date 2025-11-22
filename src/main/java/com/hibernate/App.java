package com.hibernate;

import java.util.Scanner;
import com.hibernate.entity.*;
/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
      
    	Scanner scanner=new Scanner(System.in);
    	
    	System.out.println("Which operation we have perform");
    	System.out.println("Add New Employee");
    	System.out.println("Search Employee using Name");
    	
    	System.out.println("\nEnter your choice");
    	int choice=scanner.nextInt();
    	
    	switch(choice)
    	{
    	case 1:
    	{
    		AddNewEmployee.setNewEmployee();
    		break;
    	}
    	case 2:
    	{
    		SearchEmployeeByName.SearchEmployeeByName();
    		break;
    	}
    	case 3:
    	{
    		UpdateSalary.updateSalaryById();
    		break;
    	}
    	case 4:
    	{
    		DeleteEmployeeById.deleteData();
    		break;
    	}
    	default:
    		System.out.println("illegle Choice");
    	}    	
    }
}
