package com.rays.IO;

import java.util.Scanner;

public class ReadFromConsole {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String name=sc.nextLine();
		while(!name.equals("null")) {
			System.out.println(name);
			name=sc.nextLine();

		}
	}
}
