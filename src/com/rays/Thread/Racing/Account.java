package com.rays.Thread.Racing;

public class Account {
	
	private int balance=0;

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}
	
	public synchronized void deposit(String name,int amount) {
		balance=balance+amount;
		System.out.println(name+" new balance= "+balance);
	}
}
