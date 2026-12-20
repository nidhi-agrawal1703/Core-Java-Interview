package com.rays.Thread.Racing;

public class RacingCondition extends Thread {
	
	Account data=new Account();
	
	public RacingCondition(String name) {
		super(name);
	}
	
	//Deposit five times 1000 rupees
	public void run() {
		for(int i=1;i<=5;i++) {
			data.deposit(getName(),1000);
		}
	}
	
}
