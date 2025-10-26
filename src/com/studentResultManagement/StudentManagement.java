package com.studentResultManagement;

import java.util.Scanner;

public class StudentManagement {
	
	public static String studentName[]= new String[100];
	public static int studentAge[]= new int[100];
	public static double marksObtainedInEnglish [] = new double[100];
	public static double marksObtainedInScience []= new double[100];
	public static double marksObtainedInMaths []= new double[100];
	public static String studentGrade []= new String[100];
	public static int studentRollNumber []= new int[100];
	public static Scanner sc = new Scanner(System.in);
	public static int index=0;


	public static void main(String[] args) {
		
		int option;
		System.out.println("Student Management System");
		
		while(true) {
		// Reading values from console;
		System.out.println("1. Add a student");
		System.out.println("2. Print student details");
		System.out.println("3. Print all the student details");
		System.out.println("4. Exit");
		
		System.out.println("Enter an option [1-4]");
		option=sc.nextInt();

		switch (option) {
		
		case 1:
			addStudent();
			break;
			
		case 2:
			printStudentInformation();
			break;
		
		
		case 3:
			printAllStudentInformation();
			break;
			
		case 4: 
			exitApp();
			break;
		}	

	}
	}
	
	private static void exitApp() {
		System.out.println("Exiting from application.........");
		System.exit(0);
	}

	private static void printAllStudentInformation() {
		
		for(int i=0; i< index; i++) {
			System.out.println("===================================================");
			
			System.out.println("Student Name: " + studentName[i]);
			System.out.println("Student Age: " + studentAge[i]);
			System.out.println("Student RollNumber: " + studentRollNumber[i]);

			System.out.println("Marks obtained:");
			System.out.println("English: " + marksObtainedInEnglish[i]);
			System.out.println("Science: " + marksObtainedInScience[i]);
			System.out.println("Maths: " + marksObtainedInMaths[i]);
			System.out.println("Student Grade: " + studentGrade[i]);
			
			System.out.println("===================================================");	
		}
	
	}

	private static void printStudentInformation() {
		System.out.println("printStudentInformation");
		System.out.println("Enter the index");
		int userIndex=sc.nextInt();
		
		System.out.println("Student Name: " + studentName[userIndex]);
		System.out.println("Student Age: " + studentAge[userIndex]);
		System.out.println("Student RollNumber: " + studentRollNumber[userIndex]);

		System.out.println("Marks obtained:");
		System.out.println("English: " + marksObtainedInEnglish[userIndex]);
		System.out.println("Science: " + marksObtainedInScience[userIndex]);
		System.out.println("Maths: " + marksObtainedInMaths[userIndex]);
		System.out.println("Student Grade: " + studentGrade[userIndex]);
	}

	public static void addStudent() {
		System.out.println("Enter student name");
		studentName[index] = sc.next();

		System.out.println("Enter student age");
		studentAge[index] = sc.nextInt();

		System.out.println("Enter student roll number");
		studentRollNumber[index] = sc.nextInt();

		System.out.println("Enter marks for English");
		marksObtainedInEnglish[index] = sc.nextDouble();

		System.out.println("Enter marks for Science");
		marksObtainedInScience[index] = sc.nextDouble();

		System.out.println("Enter marks for Maths");
		marksObtainedInMaths[index] = sc.nextDouble();

		// you cannot read single character from scanner class: in string format nad the
		// use charAt() method

		double totalMarksObtained = marksObtainedInEnglish[index] + marksObtainedInScience[index] + marksObtainedInMaths[index];
		double percentageObtained = totalMarksObtained / 3.0;

		if (percentageObtained >= 95) {
			studentGrade[index] = "A+";
		} else if (percentageObtained >= 90) {
			studentGrade[index] = "A";
		} else if (percentageObtained >= 85) {
			studentGrade[index] = "B+";
		} else if (percentageObtained >= 80) {
			studentGrade[index] = "B";
		} else if (percentageObtained >= 75) {
			studentGrade[index] = "C+";
		} else if (percentageObtained >= 70) {
			studentGrade[index] = "C";
		} else if (percentageObtained >= 65) {
			studentGrade[index] = "D";
		} else {
			studentGrade[index] = "F";
		}
		index++;
		System.out.println("Student information is added successfully!!!");
	}

}
