package com.rays.IO.extras;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class KeyboardToConsole {
	public static void main(String[] args) throws IOException {
		
		Scanner sc=new Scanner(System.in);
		FileWriter writer=new FileWriter("F:\\Workspace\\Core-Java-Interview\\Core-Java-Interview\\src\\com\\rays\\iofiles\\consoletokeyboard.txt");
		System.out.println("Enter Text: ");
		String data=sc.nextLine();
		while(!data.equals("null")) {
			writer.write(data);
			data=sc.nextLine();
		}
		
		
		writer.close();
		sc.close();
		
		System.out.println("Data written successfully");
	}
}
