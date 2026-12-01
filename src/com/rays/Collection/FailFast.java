package com.rays.Collection;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * 
 * @author Nidhi
 *
 */
public class FailFast {
	
	public static void main(String[] args) {
		
		ArrayList<String> list=new ArrayList<String>();
		
		list.add("Nidhi");
		list.add("Neha");
		
		Iterator it=list.iterator();
		
		list.add("Nitisha");//Element cannot be added after iterator is formed
		
		list.remove(0);//Element cannot be removed after iterator is formed
		System.out.println(list);
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
}
