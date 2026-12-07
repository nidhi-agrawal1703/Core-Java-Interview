package com.rays.Collection.StreamAPI;

import java.util.Arrays;

public class EvenOddStream {
	public static void main(String[] args) {
		
		int[] arr= {1,2,3,4,5,6,7,8,9,10};
		
		//Code to print even number
		Arrays.stream(arr)
		.filter(e->e%2==0)
		.forEach(System.out::println);
		
		//Code to print odd number
		Arrays.stream(arr)
		.filter(e->e%2!=0)
		.forEach(System.out::println);
	}
}
