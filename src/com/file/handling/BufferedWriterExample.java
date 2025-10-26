package com.file.handling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterExample {
	
	public static void main(String[] args) {
		File myFile=new File("abc.txt");
		FileWriter fw;
		BufferedWriter bw;
		try {
		 fw= new FileWriter(myFile, true);
		 bw= new BufferedWriter(fw);
		 bw.write("my work is going on");
		 bw.close();
		}catch(IOException e) {
			
		}
	}

}
