package com.hibernate.mavenProject2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

//	2. Employee Directory System
//	Table Name: employees
//	Fields:
//	id (int, PK)
//	name (String)
//	designation (String)
//	salary (double)
//	department (String)
	
//	Functionality:
//	Add new employee
//	Search employee by name
//	Update salary
//	Delete employee by ID
	
//	🔧 Purpose: Understand how to query and update single-table records.
	
	@Id
	private int id;


	private String name;
	
	private String designation;
	
	private double salary;
	
	private String department;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", designation=" + designation
				+ ", salary=" + salary + ", department=" + department + "]";
	}
	
	
}
