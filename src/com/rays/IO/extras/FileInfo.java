package com.rays.IO.extras;

import java.io.File;

public class FileInfo {
	public static void main(String[] args) {
		
		File f=new File("F:\\Workspace\\Core-Java-Interview\\Core-Java-Interview\\src\\com\\rays\\iofiles\\demo.txt");
		
		if(f.exists()) {
			//System.out.println("Hi");
			System.out.println("File name: "+f.getName());
			System.out.println("File path"+f.getAbsolutePath());
			System.out.println("File can read"+f.canRead());
			System.out.println("File can write"+f.canWrite());
			System.out.println("is File"+f.isFile());
			System.out.println("is directory"+f.isDirectory());
			System.out.println("File length"+f.length());
		}else {
			System.out.println("File Doesn't exist");
		}
	}
}
