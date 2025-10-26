package com.studentResultManageM.oops;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

import com.studentResultManageM.oops.student.management.StudentManager;

public class Runner5 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		File dataFile = new File("Student.ser");
		System.out.println("******************* STUDENT MANAGEMENT SYSTEM *******************");

		if (dataFile.exists()) {
			System.out.println("Data found!!! loading data from old student.ser file!!!!");
			StudentManager.deserializeStudentData();
		} else {
			System.out.println("No back up (student.ser) found..... Taking input from user..");
			
			
		
		}
		
		System.out.println("-------------------------------- MAIN MENU --------------------------------");
		System.out.println("1. Enroll a new studnet");
		System.out.println("2. Exit");
		System.out.println("Select Option");
		int option = sc.nextInt();
		sc.nextLine();
		
		switch(option) {
		case 1: StudentManager.enrollStudnet(sc);
			break;
		case 2: 
			System.out.println("Good Bye");
			System.exit(0);
		}

	}	
}