package com.studentResultManageM.oops;

public class Runner2 {
	
	public static void main(String[] args) {
		Student s1= new Student
				.StudentBuilder("Kapil", 15, "7028582296", "Kolhapur")
				.withMarksObtainedInEnglish(66)
				.withMarksObtainedInMaths(88).
				withMarksObtainedInScience(97).
				withRollNumber(134).
				build();
		
		s1.displayStudentInfo();
	}

}
