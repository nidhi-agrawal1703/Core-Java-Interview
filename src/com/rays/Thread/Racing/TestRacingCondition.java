package com.rays.Thread.Racing;

public class TestRacingCondition {
	
	public static void main(String[] args) {
		
		RacingCondition t1=new RacingCondition("Nidhi");
		RacingCondition t2=new RacingCondition("Neha");
		
		t1.start();
		t2.start();
	}
}
