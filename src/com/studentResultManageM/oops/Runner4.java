package com.studentResultManageM.oops;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class Runner4 {

	public static void main(String[] args) {

		File dataFile = new File("Student.ser");
		System.out.println("******************* STUDENT MANAGEMENT SYSTEM *******************");

		if (dataFile.exists()) {
			System.out.println("Data found!!! loading data from old student.ser file!!!!");
			deserializeData();
		} else {
			System.out.println("No back up (student.ser) found..... Taking input from user..");
			Scanner sc = new Scanner(System.in);
			System.out.println("How many student info you would like to store...");
			int sizeOfStudentArray = sc.nextInt();
			Student studentArray[] = new Student[sizeOfStudentArray];
			sc.nextLine();

			for (int index = 0; index < studentArray.length; index++) {

				System.out.println("Enter student name");
				String studentName = sc.nextLine();
				System.out.println("Enter student age");
				int studentAge = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter student address");
				String studentAddress = sc.nextLine();
				System.out.println("Enter parent contactNumber");
				String parentContactNumber = sc.nextLine();

				System.out.println("Enter student RollNumber");
				int rollNumber = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter marks obtain in english");
				int marksObtainEnglish = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter marks obtain in math");
				int marksObtainMaths = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter marks obtain in science");
				int marksObtainScience = sc.nextInt();
				sc.nextLine();

				System.out.println("Is the student a sport student? (Yes or No)");
				String isSportStudent = sc.nextLine();
				if (isSportStudent.equalsIgnoreCase("Yes")) {
					System.out.println("Enter student score in sports");
					int scoreInSports = sc.nextInt();
					sc.nextLine();
					Student s1 = new SportStudent.SportStudentBuilder(studentName, studentAge, parentContactNumber,
							studentAddress).withSportScore(scoreInSports).withMarksObtainedInEnglish(marksObtainEnglish)
							.withMarksObtainedInScience(marksObtainMaths).withMarksObtainedInMaths(marksObtainScience)
							.withRollNumber(rollNumber).build();
					System.out.println(s1);
					studentArray[index]=s1;
				} else if (isSportStudent.equalsIgnoreCase("no")) {

					Student s = new RegularStudent.RegularStudentBuilder(studentName, studentAge, parentContactNumber,
							studentAddress).withMarksObtainedInEnglish(marksObtainEnglish)
							.withMarksObtainedInMaths(marksObtainMaths).withMarksObtainedInScience(marksObtainScience)
							.withRollNumber(rollNumber).build();
					System.out.println(s);
					studentArray[index]=s;
				} else {
					throw new IllegalArgumentException("Option to enter is Yes or No......");
				}
			}

			for(Student x:studentArray) {
				System.out.println(x);
			}
			serializeData(studentArray);


//		Student[] studentArray= new Student[3];
//		studentArray[0]=s;
//		studentArray[1]=s1;
//		studentArray[2]=s3;
//		serializeData(studentArray);
		}

	}

	public static void deserializeData() {
		File file = new File("Student.ser");
		FileInputStream fis;
		ObjectInputStream ois;
		Student[] data = null;
		try {
			fis = new FileInputStream(file);
			ois = new ObjectInputStream(fis);
			data = (Student[]) ois.readObject();
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		for (Student x : data) {
			System.out.println(x);
		}
	}

	public static void serializeData(Student[] studentArray) {
		File file = new File("Student.ser");
		FileOutputStream fos;
		ObjectOutputStream oos;

		try {
			fos = new FileOutputStream(file);
			oos = new ObjectOutputStream(fos);
			oos.writeObject(studentArray);
			System.out.println("Data stored successfully");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}