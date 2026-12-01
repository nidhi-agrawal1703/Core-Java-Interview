package com.rays.Collection.Map;

import java.util.HashMap;
import java.util.Map;

public class TestMapMethods {
	public static void main(String[] args) {
		
		Map<Integer,String> m=new HashMap<Integer,String>();
		
		//1.put
		m.put(101, "Nidhi");
		m.put(102, "Neha");
		m.put(103, "Nitisha");
		m.put(104,"Nikita");
		
		//2.size
		System.out.println("Size of map is"+m.size());
		
		//3.isEmpty
		System.out.println("Is Map Empty"+m.isEmpty());
		
		//4.get
		System.out.println(m.get(101));
		
		//5.containsKey
		System.out.println("Does it contains 101 "+m.containsKey(101));
		
		//6.containsValue
		System.out.println("Does it contains value Nidhi"+m.containsValue("Nidhi"));
		
		//7.keySet
		System.out.println(m.keySet());
		
		//8.values
		System.out.println(m.values());
		
		//9.remove
		m.remove(102);
		System.out.println(m);
	
		//11.entrySet()
		System.out.println("Entries="+m.entrySet());
		
		//10.clear
		m.clear();
		System.out.println(m);
		
	
	
	}
}
