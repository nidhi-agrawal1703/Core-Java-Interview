package com.rays.Thread.Racing;

public class RacingCondition extends Thread {
	
	String name;
	
	public static Account data=new Account();
	
	public RacingCondition(String name) {
		this.name=name;
	}
	
	//Deposit five times 1000 rupees
	public void run() {
		
		for(int i=1;i<=5;i++) {
			data.deposit(name,1000);
		}
	}
	
}
