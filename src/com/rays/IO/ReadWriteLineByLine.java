package com.rays.IO;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadWriteLineByLine {
	public static void main(String[] args) throws IOException {
		
		BufferedReader reader=new BufferedReader(new FileReader("src\\com\\rays\\iofiles\\demo.txt"));
		BufferedWriter writer=new BufferedWriter(new FileWriter("src\\com\\rays\\iofiles\\readwritelinebyline.txt"));
		
		String data=reader.readLine();
		while(data!=null) {
			System.out.println(data);
			writer.write(data);
			writer.newLine();
			data=reader.readLine();
		}
		reader.close();
		writer.close();
	}
}
