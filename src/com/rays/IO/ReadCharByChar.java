package com.rays.IO;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
/**
 * FileReader is used to read characters from a text file
 * FileWriter is used to write characters to a text file
 * (-1) means end of file
 * @author Nidhi
 *
 */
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
