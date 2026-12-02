package com.rays.Collection.Queue;

import java.util.LinkedList;
import java.util.Queue;
/**
 * Queue follows FIFO(First-In-First-Out)
 * @author Nidhi
 *
 */
public class TestQueueMethods {
	public static void main(String[] args) {
		
		Queue<String> q=new LinkedList<>();
		
		q.offer("One");//offer() will add the element
		q.offer("Two");
		q.add("Three");
		
		System.out.println(q.peek());//Peek will retrieve the element and not remove it
		
		System.out.println(q.poll());//Poll will retrieve the element and remove it
		
		System.out.println(q);
		
		System.out.println(q.element());
	}
}
