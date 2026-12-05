package com.rays.Collection.Comparator;

import java.util.Comparator;

public class EmployeeOrderById implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		return o1.getId()-o2.getId();
	}

}
