package com.rays.IO.Serialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestAccount {
	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		Account a=new Account(1,"Nidhi",100);
		
		System.out.println("Before Serialization "+a);
		
		ObjectOutputStream out= new ObjectOutputStream(new FileOutputStream("src\\com\\rays\\iofiles\\account.txt"));
		
		out.writeObject(a);
		
		System.out.println(out);
		
		out.close();
		
		ObjectInputStream in =new ObjectInputStream(new FileInputStream("src\\\\com\\\\rays\\\\iofiles\\\\account.txt"));
		
		System.out.println(in.readObject());
		
		in.close();
	}
}
