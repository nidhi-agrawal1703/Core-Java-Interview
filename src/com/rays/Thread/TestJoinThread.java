package com.rays.Thread;

public class TestJoinThread {
	
	public static void main(String[] args) {
		
		JoinThread t1=new JoinThread("Ram");
		JoinThread t2=new JoinThread("Lakshman");
		
		t1.start();
		
		try {
			t1.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		t2.start();
	}
}
