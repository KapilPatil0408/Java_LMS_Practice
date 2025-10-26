package com.studentResultManageM.oops;

public class Runner {

	public static void main(String[] args) {

		Person s1 = new Student("Kapil",16,"9087456754","Address 1", 65, 87,67,78);
		Person s2 = new Student("Nikhil",14,"9087456755","Address 3", 90, 45,67,60);
		((Student) s1).calculateTotalMarks();
		((Student) s1).calculatePercentage();
		((Student) s1).calculateGrade();
		((Student) s1).displayStudentInfo();
	//	s1.updateInformation("Pune", "9876543210");
		((Student) s2).calculateTotalMarks();
		((Student) s2).calculatePercentage();
		((Student) s2).calculateGrade();
		((Student) s2).displayStudentInfo();
		
		
//		Person t1=new Teacher("Shinde",32,"7689004005","Address 567","T355","Maths",0);
//		((Teacher) t1).displayEmployeeInfo();
//		t1.updateInformation("Mumbai", "9876549090");
//		((Teacher) t1).displayEmployeeInfo();
		
		
		System.out.println("Total Persons joined today:- "+Person.getTotalPersonCount());
		System.out.println("Total Students joined today:- "+Student.getTotalStudentCount());
		System.out.println("Total Teachers joined today:- "+Teacher.getTeacherCount());
		
//		
//		Student s2 = new Student("Nikhil",16, 45, 58,79,56,"Address 2", "9087456894");
//		s2.calculateTotalMarks();
//		s2.calculatePercentage();
//		s2.calculateGrade();
//		s2.displayStudentInfo();
		
//		Teacher t=new Teacher("Thorat",37,"7689004004","Address2","T354","Science",5);
//		t.displayEmployeeInfo();
//		
//		Teacher t1=new Teacher("Shinde",32,"7689004005","Address 567","T355","Maths",0);
//		t1.displayEmployeeInfo();
//		
//		Teacher t3=new Teacher("Shaikh",42,"7689004008","Address 786","T299","English",10);
//		t3.displayEmployeeInfo();
		
//		Teacher t4=new Teacher("Patil",28,"7689004045","Address 6","T394","English",5);
//		t4.displayEmployeeInfo();;
		
		
	}

}
