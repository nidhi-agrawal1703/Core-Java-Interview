package com.rays.Collection.EqualsHashCode;

import java.util.HashSet;

public class TestSetEHC {
	
	public static void main(String[] args) {
		
		Employee e1=new Employee(1,"Nidhi",10000);
		Employee e2=new Employee(2,"Neha",10001);
		Employee e3=new Employee(3,"Nivedhi",10002);
		
		Employee e4=new Employee(1,"Nidhi",10000);
		
		HashSet set=new HashSet();
		
		set.add(e1);//hashcode() is called
		set.add(e2);//hashcode() is called
		set.add(e3);//hashcode() is called
		set.add(e4);//hashcode() is called,then equals() is called
		
		System.out.println(set.size());//Size=3
		System.out.println("Contains e1"+set.contains(e2));
		System.out.println(set.remove(e4));
		System.out.println(set.contains(e1));
	}
}
