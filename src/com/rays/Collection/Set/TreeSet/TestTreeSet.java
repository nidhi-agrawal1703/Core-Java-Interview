package com.rays.Collection.Set.TreeSet;

import java.util.Iterator;
import java.util.TreeSet;

/**
 * TreeSet is similar to HashSet except,
 * it sorts the elements in ascending order
 * @author Nidhi
 *
 */
public class TestTreeSet {
	
	public static void main(String[] args) {
		
		TreeSet set=new TreeSet();
		
		set.add("One");
		set.add("Two");
		set.add("Three");
		set.add("Seven");
		
		
		Iterator it=set.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
	
}
