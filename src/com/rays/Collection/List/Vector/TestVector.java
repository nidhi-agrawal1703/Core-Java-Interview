package com.rays.Collection.List.Vector;

import java.util.Vector;
/**
 * Vector is same as ArrayList,but
 * Vector methods are synchronized for thread safety
 * @author Nidhi
 *
 */
public class TestVector {
	
	public static void main(String[] args) {
		
		Vector v=new Vector();
		
		//1.addd()
		//Add Elements to vector
		v.add("One");
		v.add("Two");
		v.add("THree");
		v.add("Four");
		v.add("Five");
		
		System.out.println(v);
		
		//2.size()
		//Tells total size of vector
		System.out.println("Size of vector list: "+v.size());
		
		//3.get(index)
		//Accessing the element
		System.out.println("Second element in vector list:"+v.get(1));
		
		//4.remove()
		System.out.println(v.remove(1));
		
		
	}
}
