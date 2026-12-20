package com.rays.Thread.ByThreadClass;
/**
 * Thread can be created by 2 ways
 * First one is by extending Thread class
 * Another is by implementing Runnable Interface
 * @author Nidhi
 *
 */
public class ByThread extends Thread {
	
	String name=null;
	
	public ByThread(String name) {
		this.name=name;
	}
	
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println(i+"="+name);
		}
	}
}
