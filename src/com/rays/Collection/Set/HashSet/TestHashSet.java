package com.rays.Collection.Set.HashSet;

import java.util.HashSet;
import java.util.Iterator;
/**
 * 
 * @author Nidhi
 *
 */
public class TestHashSet {
	
	public static void main(String[] args) {
		
		HashSet<String> set=new HashSet<String>();
		
		set.add("One");
		set.add("55");
		set.add(null);
		set.add(null);
		
		Iterator<String> it=set.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
}
