package com.rays.Collection.StreamAPI;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestEmployee {
	
	public static void main(String[] args) {
		
		List<Employee> list=new ArrayList();
		
		Employee e1=new Employee("Neha",100);
		Employee e2=new Employee("Nitisha",200);
		Employee e3=new Employee("Adarsh",300);
		Employee e4=new Employee("Soumya",400);
		Employee e5=new Employee("zain",500);
		
		list.add(e1);
		list.add(e2);
		list.add(e3);
		list.add(e4);
		list.add(e5);
		
		System.out.println("--------------FirstHighest--------------------");
		list.stream()
		.map(e->e.getSalary())
		.distinct()
		.sorted(Comparator.reverseOrder())
		.limit(1)
		.forEach(System.out::println);
		
		System.out.println("---------------------SecondHighest-------------------");
		list.stream()
		.map(e->e.getSalary())
		.distinct()
		.sorted(Comparator.reverseOrder())
		.skip(1)
		.limit(1)
		.forEach(System.out::println);
		
		System.out.println("------------Salary Greater than 200-------------");
		list.stream()
		.filter(e->e.getSalary()>200)
		.forEach(System.out::println);
	}
	
	
}
