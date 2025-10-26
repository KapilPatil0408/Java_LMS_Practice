package com.file.handling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FindLongestWordInFile {

	public static void main(String[] args) {
		File file=new File("abc.txt");
		FileReader fr;
		BufferedReader br;
		String line;
		String largestWord="";
		try {
			 fr=new FileReader(file);
			 br=new BufferedReader(fr);
			 while((line=br.readLine()) !=null) {
				 line =br.readLine();
				 String words[]=line.split(" ");
				 for(String word:words) {
					 if(word.length()>largestWord.length()) {
						 largestWord= word;
					 }
				 }
			 }
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(largestWord);
	}
}
