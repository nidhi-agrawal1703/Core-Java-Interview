package com.rays.Thread;

public class TestPriorityThread {
	public static void main(String[] args) {
		
		PriorityThread t1=new PriorityThread("Nidhi");
		PriorityThread t2=new PriorityThread("Neha");
		
		t1.setPriority(1);
		t2.setPriority(10);
		
		// t1.setPriority(Thread.MAX_PRIORITY);
		
		t1.start();
		t2.start();
	}
}
