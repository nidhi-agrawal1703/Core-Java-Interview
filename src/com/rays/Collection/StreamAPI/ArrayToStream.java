package com.rays.Collection.StreamAPI;

import java.util.Arrays;
import java.util.stream.Stream;

public class ArrayToStream {
	
	public static void main(String[] args) {
		
		String[] str= {"nidhi","abc"};
		Stream stream=Arrays.stream(str);//Used to convert from array to stream
		stream.sorted()//Arrange stream contents into ascending order 
		.forEach(System.out::println);
	}
}
