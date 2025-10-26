package com.file.handling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderRunner {

	public static void main(String[] args) {

		File myFile=new File("abc.txt");
		FileReader fr;
		int data = 0;
		try {
			fr= new FileReader(myFile);
			while(data!=-1) {
			data=fr.read();
			System.out.print((char)data);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
