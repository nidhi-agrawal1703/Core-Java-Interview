package com.rays.Thread.ByThreadClass;

public class TestByThread {
	public static void main(String[] args) {
		
		ByThread t1=new ByThread("Nidhi");
		ByThread t2=new ByThread("Neha");
		
		t1.start();
		t2.start();
	}
}
