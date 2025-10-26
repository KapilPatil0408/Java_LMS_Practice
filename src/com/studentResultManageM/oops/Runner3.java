package com.studentResultManageM.oops;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class Runner3 {

	public static void main(String[] args) {
	
		
	
	Scanner sc= new Scanner(System.in);
	
		
	File dataFile=new File("Student.ser");
	
	if(dataFile.exists()) {
		System.out.println("Data found!!! loading data from old student.ser file!!!!");
		deserializeData();
	}else {
		System.out.println("Data not found!!! Entering new data!!!");
		Student s= new RegularStudent.RegularStudentBuilder("nikhil", 16, "7028582296","kolhapur")
				.withMarksObtainedInEnglish(56)
				.withMarksObtainedInMaths(97)
				.withMarksObtainedInScience(95)
				.withRollNumber(345)
				.build();
	
		Student s1= new SportStudent.SportStudentBuilder("kapil", 12, "7028582276","kolhapur")
		   .withSportScore(80)
		   .withMarksObtainedInEnglish(46)
		   .withMarksObtainedInScience(97)
		   .withMarksObtainedInMaths(98)
		   .withRollNumber(450)
		   .build();
		
		Student s3= new SportStudent.SportStudentBuilder("kagtl", 15, "7028582006","kolhapur")
				   .withSportScore(70)
				   .withMarksObtainedInEnglish(43)
				   .withMarksObtainedInScience(35)
				   .withMarksObtainedInMaths(45)
				   .withRollNumber(406)
				   .build();

		Student[] studentArray= new Student[3];
		studentArray[0]=s;
		studentArray[1]=s1;
		studentArray[2]=s3;
		serializeData(studentArray);
	}
		
}

	public static void deserializeData() {
		File file=new File("Student.ser");
		FileInputStream fis;
		ObjectInputStream ois;
		Student [] data = null;
		try {
			fis = new FileInputStream(file);
			ois= new ObjectInputStream(fis);
			data= (Student[])ois.readObject();
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		for(Student x:data) {
			System.out.println(x);
		}
	}

	public static void serializeData(Student[] studentArray) {
		File file=new File("Student.ser");
		FileOutputStream fos;
		ObjectOutputStream oos;
		
		try {
			fos= new FileOutputStream(file);
			oos= new ObjectOutputStream(fos);
			oos.writeObject(studentArray);
			System.out.println("Data stored successfully");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}