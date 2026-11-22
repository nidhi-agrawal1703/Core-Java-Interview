package com.rays.Collection.List.ArrayList;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ReverseArrayList {
	public static void main(String[] args) {
		ArrayList<String> c=new ArrayList();
		
		c.add("One");
		c.add("two");
		c.add("three");
		c.add("four");
		
		System.out.println("List before reverse: "+c);
		//Collections.reverse(c);
		//System.out.println("List after reverse "+c);
		
		for(int i=c.size()-1;i>=0;i--) {
			System.out.println(c.get(i));
		}
		
		
	}
}
