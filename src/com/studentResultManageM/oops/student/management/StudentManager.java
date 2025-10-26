package com.studentResultManageM.oops.student.management;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

import com.studentResultManageM.oops.RegularStudent;
import com.studentResultManageM.oops.SportStudent;
import com.studentResultManageM.oops.Student;

public class StudentManager {

	public static void enrollStudnet(Scanner sc) {
		ArrayList<Student> studentList = new ArrayList<Student>();

		while (true) {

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
				// studentArray[index]=s1;

				studentList.add(s1);
			} else if (isSportStudent.equalsIgnoreCase("no")) {

				Student s = new RegularStudent.RegularStudentBuilder(studentName, studentAge, parentContactNumber,
						studentAddress).withMarksObtainedInEnglish(marksObtainEnglish)
						.withMarksObtainedInMaths(marksObtainMaths).withMarksObtainedInScience(marksObtainScience)
						.withRollNumber(rollNumber).build();
				System.out.println(s);
				studentList.add(s);
			} else {
				throw new IllegalArgumentException("Option to enter is Yes or No......");
			}
			System.out.println("Studnet info added!! Do you wish to add another student (Yes/No)");
			String choice = sc.nextLine();
			if (choice.equalsIgnoreCase("No")) {
				break;
			}
		}

		serializeStudentData(studentList);
	}

	public static void deserializeStudentData() {
		File file = new File("Student.ser");
		FileInputStream fis;
		ObjectInputStream ois;
		ArrayList<Student> studentList = new ArrayList<Student>();
		Student[] data; // Student Array only for backward compatibility
		try {
			fis = new FileInputStream(file);
			ois = new ObjectInputStream(fis);
			Object obj = ois.readObject(); // Reading the Object
			if (obj instanceof Student[]) { // Check the type of Object? insranceOf
				data = (Student[]) obj; // Store it inside the array
				for (Student s : data) { // traversing the array
					studentList.add(s); // store inside the arrayList
				}
				serializeStudentData(studentList); // serialize data.. updating ser file
			} else if (obj instanceof ArrayList<?>) { // ? wildCard dimension can be of anything
				for (Object o : (ArrayList<?>) obj) {
					if (o instanceof Student) {
						studentList.add((Student) o); // add it into studentList
					}
				}
			}

		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		for (Student x : studentList) {
			System.out.println(x);
		}
	}

	public static void serializeStudentData(ArrayList<Student> studentList) {
		File file = new File("Student.ser");
		// Deserialize data
		ArrayList<Student> oldStudentList = new ArrayList<Student>();
		FileInputStream fis;
		ObjectInputStream ois;
		try {
			fis = new FileInputStream(file);
			ois = new ObjectInputStream(fis);
			Object obj = ois.readObject();
			if (obj instanceof ArrayList<?>) { // ? wildCard dimension can be of anything
				for (Object o : (ArrayList<?>) obj) {
					if (o instanceof Student) {
						oldStudentList.add((Student) o); // add it into studentList
					}
				}
			}
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		//old student list data you add the new ArrayList
		oldStudentList.addAll(studentList); // appending new list to old list

		FileOutputStream fos;
		ObjectOutputStream oos;

		try {
			fos = new FileOutputStream(file);
			oos = new ObjectOutputStream(fos);
			oos.writeObject(oldStudentList);
			System.out.println("Data stored successfully");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
