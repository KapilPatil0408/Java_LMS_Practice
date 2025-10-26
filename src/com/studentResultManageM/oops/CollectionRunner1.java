package com.studentResultManageM.oops;

public class CollectionRunner1 {

	public static void main(String[] args) {

		Student s1 = new SportStudent.SportStudentBuilder("kapil", 14, "7028582296","Kpolhapr")
				.withSportScore(80).withMarksObtainedInEnglish(90)
				.withMarksObtainedInScience(89).withMarksObtainedInMaths(89)
				.withRollNumber(120).build();
		
		Student s = new RegularStudent.RegularStudentBuilder("Nikhil", 16, "9637508454","Nashik")
				.withMarksObtainedInEnglish(90)
				.withMarksObtainedInMaths(78)
				.withMarksObtainedInScience(80)
				.withRollNumber(145).build();
		
		Student data[]=new Student[100];
		data[0]=s1;
		data[1]=s;
	}

}
