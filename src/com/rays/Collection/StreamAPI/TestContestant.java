package com.rays.Collection.StreamAPI;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class TestContestant {
	public static void main(String[] args) {
		
		List<Contestant> list=new ArrayList();
		
		list.add(new Contestant("Nidhi","7489933777"));
		list.add(new Contestant("Neha","8945612374"));
		list.add(new Contestant("Nitisha","8456123789"));
		list.add(new Contestant("Nivedhi","9876543212"));
		list.add(new Contestant("Nitin","9784563215"));
		
		list.stream()
		.filter(e->e.mobileNo.length()==10)
		.collect(Collectors.collectingAndThen(Collectors.toList(), e->{Collections.shuffle(e);return e.stream();}))
		.limit(2)
		.forEach(e->System.out.println(e.name+" "+e.mobileNo));
	}
}
