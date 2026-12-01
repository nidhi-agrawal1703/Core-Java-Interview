package com.rays.Collection.Map;

import java.util.HashMap;

public class MapIterator {
	public static void main(String[] args) {
		HashMap m=new HashMap();
		
		m.put(101, "Nidhi");
		m.put(102, "Neha");
		m.put(103, "Nitisha");
		m.put(104,"Nikita");
		
		for(Object o:m.entrySet()) {
			System.out.println(o);
		}
		
		for(Object o:m.keySet()) {
			System.out.println(m.get(o));
		}
		
		for(Object o:m.values())
			System.out.println(o);
	}
}
