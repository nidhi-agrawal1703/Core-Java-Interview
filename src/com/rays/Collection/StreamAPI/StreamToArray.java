package com.rays.Collection.StreamAPI;

import java.util.stream.Stream;

public class StreamToArray {
	public static void main(String[] args) {
		
		Stream<String> s=Stream.of("Nidhi","Anahita","Zabbar");
		
		String[] arr=s.toArray(e->new String[e]);
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		
		
	}
}
