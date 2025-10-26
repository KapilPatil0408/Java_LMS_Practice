package com.studentResultManageM.oops;

import java.util.Objects;

import com.student.management.system.exceptions.InvalidAddressException;
import com.student.management.system.exceptions.InvalidAgeException;
import com.student.management.system.exceptions.InvalidContactNumberException;
import com.student.management.system.exceptions.InvalidMarksException;

public abstract class Student extends Person {

	private final int rollNumber;
	private final double marksObtainedInEnglish;
	private final double marksObtainedInScience;
	private final double marksObtainedInMaths;
	protected final double totalMarks;
	protected String grade;
	protected double percentage;
	private static int studentCount = 0;

//	public Student(String name, int age, String contactNumber, String address, int rollNumber,
//			double marksObtainedInEnglish, double marksObtainedInScience, double marksObtainedInMaths) {
//		super(name, age, contactNumber, address);
//		if (validateMarks(marksObtainedInMaths) && validateMarks(marksObtainedInEnglish)
//				&& validateMarks(marksObtainedInScience) && validateAge(age) && validateRollNumber(rollNumber)
//				&& validateAddress(address) && validateContactNumber(contactNumber)) {
//			this.rollNumber = rollNumber;
//			this.marksObtainedInEnglish = marksObtainedInEnglish;
//			this.marksObtainedInScience = marksObtainedInScience;
//			this.marksObtainedInMaths = marksObtainedInMaths;
//			studentCount++;
//		}
//	}

	protected Student(StudentBuilder studentBuilder) {
		super(studentBuilder.name, studentBuilder.age, studentBuilder.contactNumber, studentBuilder.address);
		this.marksObtainedInEnglish = studentBuilder.marksObtainedInEnglish;
		this.marksObtainedInMaths = studentBuilder.marksObtainedInMaths;
		this.marksObtainedInScience = studentBuilder.marksObtainedInScience;
		this.rollNumber = studentBuilder.rollNumber;
		totalMarks = calculateTotalMarks();

		studentCount++;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public int hashCode() {
		return Objects.hash(age, grade, marksObtainedInEnglish, marksObtainedInMaths, marksObtainedInScience, name,
				percentage, rollNumber, totalMarks);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && Objects.equals(grade, other.grade)
				&& Double.doubleToLongBits(marksObtainedInEnglish) == Double
						.doubleToLongBits(other.marksObtainedInEnglish)
				&& Double.doubleToLongBits(marksObtainedInMaths) == Double.doubleToLongBits(other.marksObtainedInMaths)
				&& Double.doubleToLongBits(marksObtainedInScience) == Double
						.doubleToLongBits(other.marksObtainedInScience)
				&& Objects.equals(name, other.name)
				&& Double.doubleToLongBits(percentage) == Double.doubleToLongBits(other.percentage)
				&& rollNumber == other.rollNumber
				&& Double.doubleToLongBits(totalMarks) == Double.doubleToLongBits(other.totalMarks);
	}

	public int getRollNumber() {
		return rollNumber;
	}

	private boolean validateRollNumber(int rollNumber) {
		if (rollNumber >= 1) {
			return true;
		} else {
			System.out.println("Invalid roll number");
			return false;
		}
	}

	public static int getTotalStudentCount() {
		return studentCount;
	}

	public int getAge() {
		return age;
	}

	public double getMarksObtainedInEnglish() {
		return marksObtainedInEnglish;
	}

	public double getMarksObtainedInScience() {
		return marksObtainedInScience;
	}

	public double getMarksObtainedInMaths() {
		return marksObtainedInMaths;
	}

	private boolean validateMarks(double marksObtainForStudent) {
		if (marksObtainForStudent >= 100 || marksObtainForStudent < 0) {
			throw new InvalidMarksException("Invalid marks.. Marks should be between 0 to 100.");
		} else {
			return true;
		}
	}

	public double getTotalMarks() {
		return totalMarks;
	}

	public double getPercentage() {
		return percentage;
	}

	public String getGrade() {
		return grade;
	}

	public String getAddress() {
		return address;
	}

	public String getcontactNumber() {
		return contactNumber;
	}

	public final double calculateTotalMarks() {
		double totalMarks = marksObtainedInEnglish + marksObtainedInMaths + marksObtainedInScience;
		return totalMarks;
	}

	public abstract double calculatePercentage();

	public final String calculateGrade() {
		String grade = null;
		if (percentage == 0) {
			System.out.println("Can not calculate grades.");
		} else {
			grade = GradePolicy.calculateGrade(percentage);
		}
		return grade;
	}

	public void displayStudentInfo() {
		System.out.println("---------Student Information---------");
		System.out.println("NAME: " + name);
		System.out.println("AGE: " + age);
		System.out.println("ROLL NUMBER: " + rollNumber);
		System.out.println("PHONE NUMBER: " + contactNumber);
		System.out.println("ADDRESS : " + address);
		System.out.println("ENGLISH MARKS: " + marksObtainedInEnglish);
		System.out.println("SCIENCE MARKS: " + marksObtainedInScience);
		System.out.println("MATHS MARKS: " + marksObtainedInMaths);
		System.out.println("---------------------------------------");
		System.out.println("TOTAL MARKS: " + totalMarks);
		System.out.println("PERCENTAGE: " + percentage);
		System.out.println("GRADE: " + grade);
		System.out.println("==========================================");
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", rollNumber=" + rollNumber + ", age=" + age + ", marksObtainedInEnglish="
				+ marksObtainedInEnglish + ", marksObtainedInScience=" + marksObtainedInScience
				+ ", marksObtainedInMaths=" + marksObtainedInMaths + ", totalMarks=" + totalMarks + ", address="
				+ address + ", contactNumber=" + contactNumber + ", grade=" + grade + ", percentage=" + percentage
				+ "]";
	}

	private boolean parentApproval() {
		return true;
	}

	public boolean updateInformation(String newAddress, String newContactNumber) {
		System.out.println("Requesting parents approval");
		boolean parentApprovalStatus = parentApproval();

		if (parentApprovalStatus) {

			if (super.updateInformation(newAddress, newContactNumber)) {
				System.out.println("Notifying parents.....");
				return true;
			}

		} else {
			System.err.println("No Approval from parents");
			return false;
		}
		return false;
	}

	public boolean updateInformation(String newAddress) {
		System.out.println("Requesting parents approval");
		boolean parentApprovalStatus = parentApproval();

		if (parentApprovalStatus) {

			if (super.updateInformation(newAddress)) {
				System.out.println("Notifying parents.....");
				return true;
			}

		} else {
			System.err.println("No Approval from parents");
			return false;
		}
		return false;
	}

	public boolean updateInformation(String newContactNumber, boolean updateInfo) {
		System.out.println("Requesting parents approval");
		boolean parentApprovalStatus = parentApproval();

		if (parentApprovalStatus) {

			if (super.updateInformation(newContactNumber, updateInfo)) {
				System.out.println("Notifying parents.....");
				return true;
			}

		} else {
			System.err.println("No Approval from parents");
			return false;
		}
		return false;
	}

	public static abstract class StudentBuilder {
		// mandatory
		private String name;
		private int age;
		private String contactNumber;
		private String address;

		// optional
		private int rollNumber;
		private double marksObtainedInEnglish;
		private double marksObtainedInScience;
		private double marksObtainedInMaths;

		public StudentBuilder(String name, int age, String contactNumber, String address) {
			if (validateAge(age) && validateAddress(address) && validateContactNumber(contactNumber)) {
				this.name = name;
				this.age = age;
				this.contactNumber = contactNumber;
				this.address = address;
			}
		}

		public StudentBuilder withMarksObtainedInEnglish(double marksObtainedInEnglish) {
			this.marksObtainedInEnglish = marksObtainedInEnglish;
			return this;
		}

		public StudentBuilder withRollNumber(int rollNumber) {
			this.rollNumber = rollNumber;
			return this;
		}

		public StudentBuilder withMarksObtainedInScience(double marksObtainedInScience) {
			this.marksObtainedInScience = marksObtainedInScience;
			return this;
		}

		public StudentBuilder withMarksObtainedInMaths(double marksObtainedInMaths) {
			this.marksObtainedInMaths = marksObtainedInMaths;
			return this;
		}

		public abstract Student build();

		private boolean validateAge(int age) {
			if (age >= 10 && age < 21) {
				return true;
			} else {
				try {
					throw new InvalidAgeException("Student age must be within 10 and 21 range.");
				} catch (InvalidAgeException e) {
					System.err.println(e.getMessage());
					e.printStackTrace();
				}
			}
			return false;
		}

		private boolean validateAddress(String address) {
			if (address.isEmpty() || address == null) {
				try {
					throw new InvalidAddressException("Enter Valid Address..");
				} catch (InvalidAddressException e) {
					System.err.println(e.getMessage());
					e.printStackTrace();
				}
				return false;
			}
			return true;
		}

		private boolean validateContactNumber(String contactNumber) {
			if (contactNumber != null && contactNumber.matches("\\d{10}")) {
				return true;
			} else {
				try {
					throw new InvalidContactNumberException("Contact number needs to be a number!");
				} catch (InvalidContactNumberException e) {
					System.err.println(e.getMessage());
					e.printStackTrace();
				}
				return false;
			}
		}

	}

}
