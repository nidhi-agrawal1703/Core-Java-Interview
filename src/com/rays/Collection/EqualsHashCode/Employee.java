package com.rays.Collection.EqualsHashCode;

public class Employee {
	
	private int id;
	private String name;
	private int salary;
	
	public Employee(int id,String name,int salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	/**
	 * Compare current object with passed object
	 * equals() is usually used while searching(contains()) and
	 * removing an object(remove())
	 */
	@Override
	public boolean equals(Object obj) {
		System.out.println("In Equals");
		
		if(obj==null) {
			return false;
		}
		
		if(!(obj instanceof Employee)) {
			return false;
		}
		
		Employee e=(Employee)obj;
		
		boolean b=this.id==e.id && this.name.equals(e.name) && this.salary==e.salary;
		
		return b;
	}
	/**
	 * Hashcode is a unique number that identifies an object in JVM
	 * hashcode() is used while adding object as keys in hash collections
	 */
	@Override
	public int hashCode() {
		
		System.out.println("In Hashcode");
		String str=id+name+salary;
		return str.hashCode();
	}
	
	@Override
	public String toString() {
		String str=id+""+name+""+salary;
		return str;
	}
}
