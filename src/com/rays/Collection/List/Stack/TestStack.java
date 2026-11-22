package com.rays.Collection.List.Stack;

import java.util.Stack;

/**
 * Stack is subclass of Vector and 
 * implements standard last-in-first-out(LIFO) stack
 * @author Nidhi
 *
 */
public class TestStack {
	
	public static void main(String[] args) {
		
		Stack s=new Stack();
		
		//1.push()
		//Adds elements in a stack
		s.push("One");
		s.push("Two");
		s.push("Three");
		s.push("Four");
		s.push("Five");
		s.push(null);
		
		System.out.println(s);
		
		//2.pop()
		//REmoves top element and returns entire stack
		System.out.println(s.pop());
		System.out.println(s);
		
		//3.peek()
		//Returns top element but doesn't removes it
		System.out.println(s.peek());
		
		
		
	}
}
