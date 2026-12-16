package com.rays.IO;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReadBinaryData {
	public static void main(String[] args) throws IOException {
		
		FileInputStream in=new FileInputStream("F:\\Workspace\\Core-Java-Interview\\Core-Java-Interview\\src\\com\\rays\\iofiles\\tomnjerry.jpg");
		FileOutputStream out=new FileOutputStream("F:\\Workspace\\Core-Java-Interview\\Core-Java-Interview\\src\\com\\rays\\iofiles\\tomnjerry1.jpeg");
		
		int ch=in.read();
		
		while(ch!=-1) {
			//System.out.println((char)ch);
			out.write(ch);
			ch=in.read();
		}
		in.close();
		out.close();
	}
}
//- FileInputStream → Binary file read karta hai.
//- FileOutputStream → Binary file write karta hai.
//- read() → Ek-ek byte read karta hai.
//- write() → Byte ko file me write karta hai.
//- -1 → End of File (EOF).
//- close() → Streams close karta hai.
//- Ye program binary data (image, pdf, audio, video) copy karne ke liye use hota hai.