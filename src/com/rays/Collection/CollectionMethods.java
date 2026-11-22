package com.rays.Collection;

import java.util.ArrayList;
import java.util.Collection;

/**
 * 
 * @author Nidhi
 *
 */
public class CollectionMethods {
	
	public static void main(String[] args) {
		
		Collection c=new ArrayList();
		
		c.add(10);
		c.add(20);
		c.add(30);
		
		System.out.println(c);
		System.out.println("add:"+c.add(40));
		System.out.println("Add All: "+c.addAll(c));
		System.out.println(c);
		System.out.println("Size:"+c.size());
		System.out.println("Is Empty: "+c.isEmpty());
		System.out.println(c.contains(10));
		System.out.println(c.containsAll(c));
		System.out.println(c.remove(10));//Remove will remove only one element from the collection
		System.out.println(c);
		System.out.println(c.removeAll(c));
		System.out.println(c);
		c.clear();
		
	}
}
