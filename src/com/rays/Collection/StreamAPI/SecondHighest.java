package com.rays.Collection.StreamAPI;

import java.util.Arrays;

public class SecondHighest {
	
	public static void main(String[] args) {
		
		int[] arr= {10,50,2,87,3,65,54,89,32};
		
		int secondHighest = Arrays.stream(arr)//Converts array into stream of integers
		        .boxed()//Converts int into Integer objects
		        .sorted((a, b) -> b - a)//Sort the elements in descending order
		        .distinct()//Removes duplicate elements
		        .skip(1)//Skips the first element
		        .findFirst()//Returns the first element from remaining stream
		        .get();//Extract the value from optional
		
		System.out.println("SEcond Highest: "+ secondHighest);
	}
}
