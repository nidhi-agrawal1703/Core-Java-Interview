package com.rays.Thread.ByRunnableInterface;

public class TestByRunnable {
	public static void main(String[] args) {
		
		Thread t1=new Thread(new ByRunnable("Ram"));
		Thread t2=new Thread(new ByRunnable("Lakshman"));
		
		t1.start();
		t2.start();
	}
}
