package com.rays.Collection.Set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
/**
 * Set can store unique and different elements
 * @author Nidhi
 *
 */
public class TestSetMethods {
	
	public static void main(String[] args) {
		
		Set s=new HashSet();
		
		s.add("One");
		s.add(2);
		s.add(null);
		s.add(null);//No matter how many duplicate elements we add only one element will be addded to set
		
		Iterator it=s.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
	}
}
