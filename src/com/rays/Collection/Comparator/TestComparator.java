package com.rays.Collection.Comparator;

import java.util.ArrayList;
import java.util.Collections;

public class TestComparator {
	public static void main(String[] args) {
		
		Employee e1=new Employee(1,"Nidhi",1000);
		Employee e2=new Employee(4,"Ram",500);
		Employee e3=new Employee(2,"Krishna",200);
		Employee e4=new Employee(7,"Adarsh",50);
		
		ArrayList list=new ArrayList();
		
		list.add(e1);
		list.add(e2);
		list.add(e3);
		list.add(e4);
		
		System.out.println("----------Order by Id-----------");
		
		EmployeeOrderById orderById=new EmployeeOrderById();
		Collections.sort(list, orderById);
		for(Object o:list) {
			System.out.println(o);
		}
		
		System.out.println("----------Order by Id Name-----------");
		EmployeeOrderByIdName orderByIdName=new EmployeeOrderByIdName();
		Collections.sort(list, orderByIdName);
		for(Object o:list) {
			System.out.println(o);
		}
		
		System.out.println("----------Order by Name-----------");
		EmployeeOrderByName orderByName=new EmployeeOrderByName();
		Collections.sort(list,orderByName);
		for(Object o:list) {
			System.out.println(o);
		}
		
	}
}
