package com.rays.IO;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadWriteValidEmail {
	
	public static void main(String[] args) throws IOException {
		
		BufferedReader br=new BufferedReader(new FileReader("F:\\Workspace\\Core-Java-Interview\\Core-Java-Interview\\src\\com\\rays\\iofiles\\email.txt"));
		BufferedWriter bw=new BufferedWriter(new FileWriter("F:\\Workspace\\Core-Java-Interview\\Core-Java-Interview\\src\\com\\rays\\iofiles\\emailmatched.txt"));
		
		String email=br.readLine();
		
		if(email.matches("^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$")) {
			System.out.println(email);
			bw.write(email);
			bw.newLine();
		}
		email=br.readLine();
		br.close();
		bw.close();
		
		System.out.println("Email Valid check successfully");
	}
}
