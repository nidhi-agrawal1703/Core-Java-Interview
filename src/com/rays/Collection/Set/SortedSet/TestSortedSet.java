package com.rays.Collection.Set.SortedSet;

import java.util.SortedSet;
import java.util.TreeSet;

/**
 * 
 * @author Nidhi
 *
 */
public class TestSortedSet {

	public static void main(String[] args) {
		
		SortedSet s=new TreeSet();
		
		s.add(1);
		s.add(2);
		s.add(4);
		s.add(13);
		s.add(5);
		
		System.out.println(s.first());
		System.out.println(s.last());
		System.out.println(s.headSet(13));//Returns all the elements smaller than 13
		System.out.println(s.tailSet(3));//Returns all elements greater than 3
		System.out.println(s.subSet(0, 3));
	}
}
