package com.file.handling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CountNumberOfLines {

	public static void main(String[] args) {

		File myFile = new File("data.txt");
		FileReader fr;
		BufferedReader br;
		String line;
		int totalLineCount=0;
		int toatlCharacterCount=0;
		try {
			fr = new FileReader(myFile);
			br= new BufferedReader(fr);
			while((line=br.readLine()) !=null) {
				System.out.println(line);
				totalLineCount++;
				toatlCharacterCount= toatlCharacterCount+line.length();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println(totalLineCount);
		System.out.println(toatlCharacterCount);
	}

}
