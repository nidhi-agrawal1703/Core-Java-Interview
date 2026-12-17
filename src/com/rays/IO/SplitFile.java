package com.rays.IO;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SplitFile {
	public static void main(String[] args) throws IOException {
		
		File file=new File("src\\com\\rays\\iofiles\\demo.txt");
		FileReader fileReader=new FileReader(file);
		BufferedReader reader=new BufferedReader(fileReader);
		
		int fileNo=1;		
		
		String line=reader.readLine();
		
		while(line!=null) {
			BufferedWriter writer=new BufferedWriter(new FileWriter("src\\com\\rays\\iofiles\\Split"+fileNo+".txt"));
			
			for(int i=1;i<=2;i++) {
				
				if(line==null) {
					break;
				}
				writer.write(line);
				writer.newLine();
				
				line=reader.readLine();
				System.out.println(line);
			}
			writer.close();
			
			System.out.println("Create file"+fileNo);
			fileNo++;
		}
		reader.close();
	}
}
