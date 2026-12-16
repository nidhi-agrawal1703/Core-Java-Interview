package com.rays.IO;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReadWritePrimitiveData {
	
	public static void main(String[] args) throws IOException {
		
//		primitive.txt file banegi.
//		Note: Is file ko Notepad me khologe to readable text nahi dikhega,
//		kyunki DataOutputStream data ko binary format me store karta hai.
		
		DataOutputStream out=new DataOutputStream(new FileOutputStream("F:\\Workspace\\Core-Java-Interview\\Core-Java-Interview\\src\\com\\rays\\iofiles\\primitive.txt"));
		out.writeInt(1);
		out.writeDouble(1.1);
		out.writeBoolean(true);
		out.writeChar('N');
		
		out.close();
		
		DataInputStream in=new DataInputStream(new FileInputStream("F:\\Workspace\\Core-Java-Interview\\Core-Java-Interview\\src\\com\\rays\\iofiles\\primitive.txt"));
		System.out.println(in.readInt());
		System.out.println(in.readDouble());
		System.out.println(in.readBoolean());
		System.out.println(in.readChar());
		
		in.close();
	}
}

//DataOutputStream lets an application write primitive Java data types to an output stream
//DataInputStream is used to read binary Java primitive data types from an input stream
//Data should be read in the same order as inserted