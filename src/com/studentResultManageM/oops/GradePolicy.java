package com.studentResultManageM.oops;

public final class GradePolicy {
	
	private static final int A_PLUSE;
	private static final int A_GRADE;
	private static final int B_PLUSE;
	private static final int B_GRADE;
	private static final int C_PLUSE;
	private static final int C_GRADE;
	private static final int D_GRADE;
	private static final int PASSING_MARKS;
	
	private GradePolicy() {
		
	}
	
	static {
		System.out.println("Grade Policy Loaded in the System");
		A_PLUSE=95;
		A_GRADE=90;
		B_PLUSE=85;
		B_GRADE=80;
		C_PLUSE=75;
		C_GRADE=70;
		D_GRADE=60;
		PASSING_MARKS=33;
	}
	
	public static String calculateGrade(double percentage) {
		if (percentage >= A_PLUSE) {
			return "A+";
		} 
		if (percentage >= A_GRADE) {
			return "A";
		} 
		if (percentage >= B_PLUSE) {
			return "B+";
		} 
		if (percentage >= B_GRADE) {
			return "B";
		} 
		if (percentage >= C_PLUSE) {
			return "C+";
		} 
		if (percentage >= C_GRADE) {
			return "C";
		} 
		if (percentage >= D_GRADE) {
			return "D";
		} 
			return "F";
	}

}
