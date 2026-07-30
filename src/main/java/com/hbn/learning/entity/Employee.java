package com.hbn.learning.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Transient;


@NamedQuery(
		name = "Employee.findEmployeeById",
		query = "from Employee where id = :i"
		)
@NamedQuery(
		name = "Employee.findEmployeeByGender",
		query = "from Employee where gender = :g"
		)
@NamedQuery(
		name = "Employee.findMaxSalary",
		query = "from Employee where salary > :s"
		)


@Entity
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name,gender;
	private int salary;

	@Transient
	private String compName;
	
	
	public Employee() {
		
	}
	
	public Employee(String name, String gender, int salary,String compName) {
		this.name = name;
		this.gender = gender;
		this.salary = salary;
		this.compName = compName;
	}

	public void setId(int id) {
		this.id = id;
	}
	public int getId() {
		return id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getGender() {
		return gender;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public int getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", salary=" + salary + "]";
	}
}
