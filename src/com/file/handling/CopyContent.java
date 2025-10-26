package com.file.handling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopyContent {
	
	public static void main(String[] args) {
		File file=new File("abc.txt");
		File destFile= new File("dest.txt");
		try(BufferedReader br=new BufferedReader(new FileReader(file));
			BufferedWriter bw=new BufferedWriter(new FileWriter(destFile))) {
			String line;
			while((line= br.readLine()) !=null) {
			System.out.println(line);
			bw.write(line);
			bw.newLine();
			}
			bw.close();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
	}

}
