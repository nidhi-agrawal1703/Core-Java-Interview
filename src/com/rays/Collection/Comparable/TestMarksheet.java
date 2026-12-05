package com.rays.Collection.Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class TestMarksheet {
	public static void main(String[] args) {
		
		Marksheet m1=new Marksheet("R07","Ram",100,100,100);
		Marksheet m2=new Marksheet("R02","Shyam",10,100,100);
		Marksheet m3=new Marksheet("R05","Krishna",99,100,100);
		Marksheet m4=new Marksheet("R01","Vijay",52,48,78);
		
		ArrayList list=new ArrayList();
		list.add(m1);
		list.add(m2);
		list.add(m3);
		list.add(m4);
		
		Collections.sort(list);
		
		for(Object o:list) {
			System.out.println(o);
		}
		
		Iterator<Marksheet> it=list.iterator();
		
		Marksheet m=null;
		
		while(it.hasNext()) {
			m=it.next();
			System.out.println(m.rollNo+":"+m.name+" "+m.physics);
		}
		
	}
}
