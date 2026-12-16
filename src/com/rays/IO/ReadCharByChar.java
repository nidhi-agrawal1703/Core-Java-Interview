package com.rays.IO;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadCharByChar {
	public static void main(String[] args) throws IOException {
		FileReader reader=new FileReader("F:\\\\Workspace\\\\Core-Java-Interview\\\\Core-Java-Interview\\\\src\\\\com\\\\rays\\\\iofiles\\\\demo.txt");
		FileWriter writer=new FileWriter("F:\\\\Workspace\\\\Core-Java-Interview\\\\Core-Java-Interview\\\\src\\\\com\\\\rays\\\\iofiles\\\\writefile.txt");
		
		int ch=reader.read();
		
		while(ch!=-1) {
			System.out.println((char)ch);
			writer.write(ch);
			ch=reader.read();
		}
		reader.close();
		writer.close();
		System.out.println("File copied successfully");
	}
}
