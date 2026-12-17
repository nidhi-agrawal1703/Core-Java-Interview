package com.rays.IO.Externalization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestEmployee {
	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		
		Employee e=new Employee(1,"Nidhi");
		
		ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("src\\com\\rays\\iofiles\\employee.txt"));
		
		System.out.println("Before Serialization "+e);
		
		out.writeObject(e);
		
		System.out.println("Serialization done successfully");
		
		ObjectInputStream in=new ObjectInputStream(new FileInputStream("src\\com\\rays\\iofiles\\employee.txt"));
		
		System.out.println(in.readObject());
		in.close();
	}
}
