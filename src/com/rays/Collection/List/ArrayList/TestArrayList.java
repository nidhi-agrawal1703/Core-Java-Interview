package com.rays.Collection.List.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class TestArrayList {
	
	public static void main(String[] args) {
		
		ArrayList<String> list=new ArrayList<String>();
		
		//1.add(element)
		list.add("1");
		list.add("2");
		list.add("3");
		list.add("4");
		
		System.out.println("After adding in list :"+list);
		
		//2.add(index,element)
		//If element already exists at that index,it is shifted by one place
		list.add(0, "10");
		System.out.println("After adding in list :"+list);
		
		//3.get(index)
		System.out.println(list.get(3));
		
		//4.set(index,element)
		//
		list.set(0, "20");
		System.out.println("After setting in list :"+list);
		
		//5.remove(index)
		list.remove(0);
		System.out.println("After removing in list :"+list);
		
		//sublist(starting index,ending index)
		List list2=list.subList(0, 3);
		System.out.println("List 2"+list2);
		
		//contains()
		System.out.println("Does list contains 1"+list.contains("1"));
		
		//6.size()
		System.out.println("List of Arraylist:"+list.size());
		
		//7.isEmpty()
		System.out.println("Whether list is empty or not"+list.isEmpty());
		
		//8.clear()
		list.clear();
		System.out.println("After clearing the list"+list);
	}
}
