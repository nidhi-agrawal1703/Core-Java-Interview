package com.rays.Collection.Queue;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class DifferenceAddOffer {
	public static void main(String[] args) {
		
		Queue<String> q=new ArrayBlockingQueue<>(2);
		
		//Fill the queue to capacity
		q.offer("Nidhi");
		q.add("Neha");
		
		//Using offer on full queue
		boolean isOffered=q.offer("Nitisha");//offer() will return false on full capacity
		System.out.println("Result of offer() when full"+isOffered);
		
		try {
			q.add("Nivedhi");//add() will raise IllegalStateException
		} catch (IllegalStateException e) {
			System.out.println("Capacity of queue is full");
		}
	}
}
