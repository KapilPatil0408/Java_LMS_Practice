package com.file.handling;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class PrintWriterExample {

	public static void main(String[] args) {
		File myFile = new File("data.txt");
		
		PrintWriter pw;
		float percentage=56.78f;
		try {
			pw= new PrintWriter(myFile);
			pw.write("This is random text \n");
			pw.write("Name\tMarks\n");
			pw.format("%-10s %-3d%n", "Kapil", 45);
			pw.format("%-10s %-3d%n", "Nikhil", 65);
			pw.format("%-10s %-3d%n", "Ajinkya", 75);
			pw.format("%-10s %-3.2f%n", "Ram", percentage);
			pw.close();
		}catch(IOException e) {
			e.printStackTrace();
		}
		
	}
}
