package com.rays.Collection.List.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListComparison {
	
	public static void main(String[] args) {
		
		ArrayList<String> list1=new ArrayList<String>();
		
		//Adding elements to the list
		list1.add("10");
		list1.add("5");
		list1.add("78");
		list1.add("67");
		list1.add("8");
		list1.add("3");
		
		List list2=list1.subList(0, 4);
		
		//containsAll
		System.out.println(list1.containsAll(list2));
		
		//retainAll
		//It modifies the original list and keeps only the common elements between two lists
		//list1.retainAll(list2);
		//System.out.println("List1 after retaining "+list1);
		
		Object[] nums=list2.toArray();
		System.out.println(nums);
		System.out.println(nums+Arrays.toString(nums));
		
	}
}
