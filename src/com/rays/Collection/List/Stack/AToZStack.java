package com.rays.Collection.List.Stack;

import java.util.Stack;

public class AToZStack {
	
	public static void main(String[] args) {
		
		Stack s=new Stack();
		
		for(char ch='a';ch<='z';ch++) {
			s.push(ch);
		}
		System.out.println(s);
		
		//Transfer objects from one stack to another
		Stack s1=new Stack();
		while(!s.empty()) {
			s1.push(s.pop());
			
		}
		System.out.println("S1:"+s1);
	}
}