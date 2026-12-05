package com.rays.Collection.EqualsHashCode;

import java.util.ArrayList;
import java.util.List;
/**
 * equals() method plays a special role to compare 
 * while contains() and remove() is called
 * @author Nidhi
 *
 */
public class TestListHC {
	public static void main(String[] args) {
		
		Employee e1=new Employee(1,"Nidhi",100000000);
		Employee e2=new Employee(2,"Yash",1000000000);
		Employee e3=new Employee(3,"Neha",100);
		
		Employee e4=new Employee(2,"Yash",1000000000);
		
		List list=new ArrayList();
		
		list.add(e1);
		list.add(e2);
		list.add(e3);
		list.add(e4);
		
		System.out.println(list);
		
		System.out.println("List size "+list.size());
		
		System.out.println(list.contains(e3));
		//equals()is called 2 times comparing objects like e2.equals(e1),e2.equals(e2) 
		//and upon finding the match returns true
		
		System.out.println(list.remove(e3));
		//equals()is called 3 times comparing objects and then removing e3
	}
}
