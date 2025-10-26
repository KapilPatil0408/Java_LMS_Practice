package com.file.handling;

import java.io.File;
import java.io.IOException;

public class FileRunner {

	public static void main(String[] args) {
		// check if file present or not

		File myFile = new File("/Users/kapil_patil/Documents/SDET Kapil/JAVA Module/Java_Practice/demo.txt");
		if (myFile.exists()) {
			System.out.println(myFile.getName() + " File is present");
			System.out.println("path: " + myFile.getAbsolutePath());
		} else {
			System.out.println(myFile.getName() + " File is not present");
		}
		
		//create new file
		File newFile= new File("/Users/kapil_patil/Documents/SDET Kapil/JAVA Module/Java_Practice/abc.txt");
		try {
		if(newFile.createNewFile()) {
			System.out.println("File "+newFile.getName()+" is successfully created!!!");
		}else {
			System.out.println("Can not create file "+newFile.getName()+" file aleady creted!!");
		}
		}
		catch(IOException e) {
			System.err.println("cannot create file "+ newFile.getName()+ " something went wrong!!!");
			e.printStackTrace();
		}
		
		//delete file 
		
		if(newFile.delete()){
			System.out.println(newFile.getName()+ " is deleted successfully!!!");
		}else {
			System.out.println("Can not delete file!!! file is not present!!");
		}

	}

}
