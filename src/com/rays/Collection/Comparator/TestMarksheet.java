package com.rays.Collection.Comparator;

import java.util.ArrayList;
import java.util.Collections;

public class TestMarksheet {
	public static void main(String[] args) {
		
		Marksheet m1=new Marksheet(1,"Nidhi",100,100,100);
		Marksheet m2=new Marksheet(2,"Neha",10,10,10);
		Marksheet m3=new Marksheet(3,"Nitisha",54,76,32);
		Marksheet m4=new Marksheet(4,"Nivedhi",50,50,10);
		
		ArrayList list=new ArrayList();
		
		list.add(m1);
		list.add(m2);
		list.add(m3);
		list.add(m4);
		
		System.out.println("--------------OrderByPhysics Ascending-------------");
		MarksheetOrderByPhysics orderByPhysicsAsc=new MarksheetOrderByPhysics();
		Collections.sort(list, orderByPhysicsAsc);
		for(Object o:list) {
			System.out.println(o);
		}
		
		System.out.println("--------------OrderByPhysics Descending-------------");
		MarksheetOrderByPhysicsDesc orderByPhysicsDescending=new MarksheetOrderByPhysicsDesc();
		Collections.sort(list, orderByPhysicsDescending);
		for(Object o:list) {
			System.out.println(o);
		}
	}
}
