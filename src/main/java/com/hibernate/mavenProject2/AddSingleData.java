package com.hibernate.mavenProject2;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.grammars.hql.HqlParser.JsonExistsOnErrorClauseContext;

import com.hibernate.mavenProject2.Utility.HibernateUtility;
import com.hibernate.mavenProject2.entity.Employee;

public class AddSingleData {

	public static void main(String[] args) {
//		Functionality:
//			Add new employee
//			Search employee by name
//			Update salary
//			Delete employee by ID
//			🔧 Purpose: Understand how to query and update single-table records
		
//		Add new employee
		Employee e = new Employee();
		
		e.setId(107);
		e.setName("rahul");
		e.setDepartment("Car");
		e.setDesignation("HR");
		e.setSalary(50000);
		
        Employee e1 = new Employee();
		
		e1.setId(102);
		e1.setName("viru");
		e1.setDepartment("Truck");
		e1.setDesignation("manger");
		e1.setSalary(25000);
		
		Employee e2 = new Employee();
		
		e2.setId(103);
		e2.setName("sanket");
		e2.setDepartment("honda");
		e2.setDesignation("menger");
		e2.setSalary(25000);
		
		Employee e3 = new Employee();
		
		e3.setId(104);
		e3.setName("RAM");
		e3.setDepartment("tracter");
		e3.setDesignation("ceo");
		e3.setSalary(70000);
		
		List<Employee> EmployeeList = new ArrayList<Employee>();
		EmployeeList.add(e);
		EmployeeList.add(e1);
		EmployeeList.add(e2);
		EmployeeList.add(e3);
		
	
//		List<Employee> em = 
//		= new ArrayList<Employee>();
		
		SessionFactory factory = HibernateUtility.getsessionFactory();
		
		Session session = factory.openSession();
		
		Transaction transaction= session.beginTransaction();
		//Search employee by name
		
		//Update salary
	
//		Employee em = session.find(Employee.class, 102);
//		System.out.println("Employee from data before update : "+em.toString());
//		em.setSalary(80000);
//		System.err.println("Employee from data after updata : "+em.toString());
			
		//Delete employee by ID
		Employee em = session.find(Employee.class, 104);
		session.remove(em);
		System.out.println(em.toString());
		
		transaction.commit();
		
		session.close();
	}
}
