package com.rays.Collection.List.Vector;

import java.util.Enumeration;
import java.util.Vector;

public class TestEnumeration {
	
	public static void main(String[] args) {
		
		Vector v=new Vector();
		
		v.add("Java");
		v.add("C");
		v.add("C++");
		v.add("Python");
		v.add("Javascript");
		
		Enumeration e=v.elements();
		
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		
	}
}
