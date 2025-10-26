package com.file.handling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterExample {
	public static void main(String[] args) {
		File newfile= new File("/Users/kapil_patil/Documents/SDET Kapil/JAVA Module/Java_Practice/abc.txt");
		try {
			newfile.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		FileWriter fileWriter;
		
		try {
			fileWriter= new FileWriter(newfile, true);
			fileWriter.write("Hello writting into file through java code!!\n");
			fileWriter.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
				
	}

}
