package com.rays.Collection.Comparator;

import java.util.Comparator;

public class EmployeeOrderByIdNameSalary implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		if(o1.getId()==o2.getId() ||  o1.getName().equals(o2.getName())) {
			return o1.getSalary()-o2.getSalary();
		}
		if(o1.getSalary()==o2.getSalary()) {
			return o1.getName().compareTo(o2.getName()) ;
		}
		return o1.getId()-o2.getId();
	}

}
