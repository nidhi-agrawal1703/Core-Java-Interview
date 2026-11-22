package com.rays.Collection.List.LinkedList;

import java.util.Iterator;
import java.util.LinkedList;

public class TestLinkedList {
	
	public static void main(String[] args) {
		
		LinkedList list=new LinkedList();
		
		list.add("Nidhi");
		list.add("Ananya");
		list.add("Neha");
		list.add("Priyanka");
		list.add("Anjali");
		
		Iterator it =list.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		System.out.println("Index of Nidhi: "+list.indexOf("Nidhi"));
		System.out.println("Get: "+list.get(2));
		System.out.println("Set: "+list.set(1, "Shobha"));//set will replace element if already present
		System.out.println(list);
		System.out.println("Get First "+list.getFirst());
		System.out.println("Get Last "+list.getLast());
	}
}
