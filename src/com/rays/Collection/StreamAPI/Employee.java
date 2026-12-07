package com.rays.Collection.StreamAPI;

public class Employee {
	
	public String name;
	public int salary;
	
	public Employee(String name,int salary) {
		this.name=name;
		this.salary=salary;
	}
	
	public String getName() {
		return name;
	}

	public int getSalary() {
		return salary;
	}
	
	@Override
	public String toString() {
		String str=name+" "+salary;
		return str;
	}
}
