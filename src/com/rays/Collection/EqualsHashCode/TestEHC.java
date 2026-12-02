package com.rays.Collection.EqualsHashCode;

public class TestEHC {
	public static void main(String[] args) {
		
		Employee e1 = new Employee(1, "abc", 100);

		Employee e2 = new Employee(1, "abc", 100);
		
		System.out.println(e1.equals(e2));//true
		
		System.out.println(e1.equals("abc"));//false
		
		System.out.println(e1.hashCode());
		
		System.out.println(e2.hashCode());
	}
}
