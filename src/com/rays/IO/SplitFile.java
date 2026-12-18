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
		
//		Jab tak file me lines available hain tab tak loop chalega.
		while(line!=null) {
			BufferedWriter writer=new BufferedWriter(new FileWriter("src\\com\\rays\\iofiles\\Split"+fileNo+".txt"));
			
//			Har file me sirf 2 lines store hogi 
			for(int i=1;i<=2;i++) {
				
//				Agar aur line nahi bachi to loop se bahar aa jao.			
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
//- BufferedReader se file line by line read hoti hai.
//- while(line != null) jab tak file me data hai tab tak chalta hai.
//- Har while iteration me ek nayi file banti hai.
//- for(i=1; i<=2) har file me sirf 2 lines likhta hai.
//- fileNo++ se next output file ka naam badal jata hai (Split1, Split2, Split3...).
