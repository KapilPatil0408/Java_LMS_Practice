package com.file.handling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class BufferReaderExample {

	public static void main(String[] args) {

		File myFile= new File("abc.txt");
		FileReader fr;
		BufferedReader br = null;
		String line;
		try {
			fr= new FileReader(myFile);
			br= new BufferedReader(fr);
			while((line= br.readLine()) !=null) {
			System.out.println(line);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		finally {
			try {
				br.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			}
	}

}
