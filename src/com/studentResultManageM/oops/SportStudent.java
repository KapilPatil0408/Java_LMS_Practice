package com.studentResultManageM.oops;

public class SportStudent extends Student {

	private double sportScore;

	private SportStudent(StudentBuilder studentBuilder) {
		super(studentBuilder);
		this.sportScore = ((SportStudentBuilder) studentBuilder).sportScore;
		percentage = calculatePercentage();
		grade = calculateGrade();
	}
	


	@Override
	public String toString() {
		return "SportStudent [sportScore=" + sportScore + ", totalMarks=" + totalMarks + ", grade=" + grade
				+ ", percentage=" + percentage + ", name=" + name + ", age=" + age + ", contactNumber=" + contactNumber
				+ ", address=" + address + ", getMarksObtainedInEnglish()=" + getMarksObtainedInEnglish()
				+ ", getMarksObtainedInScience()=" + getMarksObtainedInScience() + ", getMarksObtainedInMaths()="
				+ getMarksObtainedInMaths() + "]";
	}

	@Override
	public double calculatePercentage() {
//		System.out.println("Total Marks"+getTotalMarks());
//		System.out.println("Sports score"+ sportScore);
		double academicPercentage = getTotalMarks() / 3.0;
		double finalPercentage = (academicPercentage * .8) + (sportScore * 0.2);
		return finalPercentage;
	}

	public static class SportStudentBuilder extends StudentBuilder {
		private double sportScore;

		public SportStudentBuilder(String name, int age, String contactNumber, String address) {
			super(name, age, contactNumber, address);
		}

		public SportStudentBuilder withSportScore(double sportScore) {
			if (sportScore >= 0 && sportScore <= 100) {
				this.sportScore = sportScore;
			}
			return this;
		}

		@Override
		public Student build() {
			Student s = new SportStudent(this);
			return s;
		}
	}
}
