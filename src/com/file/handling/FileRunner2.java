package com.file.handling;

import java.io.File;

public class FileRunner2 {

	public static void main(String[] args) {
		File file = new File("demo.txt");
		System.out.println(file.getName());
		System.out.println(file.getAbsolutePath());
		System.out.println(file.isFile());
		System.out.println(file.isDirectory());

		File logDirectory = new File("logs");
		logDirectory.mkdir();

		System.out.println("can read??" + file.canRead());
		System.out.println("can write??" + file.canWrite());
		System.out.println("Can execute??"+ file.canExecute());
		System.out.println("Parent folder"+ file.getParent());
		System.out.println("size of file"+file.length());
	}

}
