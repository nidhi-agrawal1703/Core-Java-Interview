package com.rays.Collection.Set.LinkedHashSet;

import java.util.Iterator;
import java.util.LinkedHashSet;

/**
 * 
 * LinkedHashSet is similar to HashSet,except
 * it maintains the insertion order while iteration
 * @author Nidhi
 *
 */
public class TestLinkedHashSet {
	
	public static void main(String[] args) {
		
		LinkedHashSet set=new LinkedHashSet();
		
		set.add("One");
		set.add(54);
		set.add(null);
		set.add(true);
		set.add('a');
		
		Iterator it=set.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
	}
}
