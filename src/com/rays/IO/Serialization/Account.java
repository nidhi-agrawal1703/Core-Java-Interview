package com.rays.IO.Serialization;

import java.io.Serializable;

public class Account implements Serializable{
	
	public transient int id;
	String name;
	int balance;
	
	public Account(int id,String name,int balance) {
		this.id=id;
		this.name=name;
		this.balance=balance;
	}
	
	@Override
	public String toString() {
		
		return id+" "+name+" "+balance;
	}

}
