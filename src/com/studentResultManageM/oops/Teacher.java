package com.studentResultManageM.oops;

import com.student.management.system.exceptions.InvalidAgeException;
import com.student.management.system.exceptions.InvalidEmpIdException;
import com.student.management.system.exceptions.InvalidSubjectException;

public final class Teacher extends Person {

	private String employeeId;
	private String subject;
	private int yearsOfExperience;
	private double salary;
	private static int teacherCount;

	private static final double BASE_SALARY = 30000;
	private static final double EXPERIENCE_BONUS = 2000;

	public Teacher(String name, int age, String contactNumber, String address, String employeeId, String subject,
			int yearsOfExperience) {
		super(name, age, contactNumber, address);
		if (validateAge(age) && validateContactNumber(contactNumber) && validateAddress(address)
				&& validateEmployeeId(employeeId) && validateSubject(subject)
				&& validateYearsOfExperience(yearsOfExperience)) {
			this.employeeId = employeeId;
			this.subject = subject;
			this.yearsOfExperience = yearsOfExperience;
			calculateSalary();
			teacherCount++;
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (validateAge(age)) {
			this.age = age;
		}
	}

	public boolean validateAge(int age) {
		if (age >= 21 && age <= 65) {
			return true;
		} else {
			try {
			throw new InvalidAgeException("Age should be greater than 21 and less than 65.");
			}catch(InvalidAgeException e) {
				System.err.println(e.getMessage());
				e.printStackTrace();
			}
		}
		return false;
	}
	
	public static int getTeacherCount() {
		return teacherCount;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public boolean validateContactNumber(String contactNumber) {
		if (contactNumber != null && contactNumber.matches("\\d{10}")) {
			return true;
		} else {
			System.err.println("Invalid phone number");
			return false;
		}

	}

	public void setContactNumber(String contactNumber) {
		if (validateContactNumber(contactNumber)) {
			this.contactNumber = contactNumber;
		}
	}

	public String getAddress() {
		return address;
	}

	private boolean validateAddress(String address) {
		if (!address.isEmpty()) {
			return true;
		} else {
			System.err.println("Invalid Address");
			return false;
		}
	}

	private boolean validateSubject(String subject) {
		if (!subject.isEmpty()) {
			return true;
		} else {
			throw new InvalidSubjectException("Invalid Employee Id.");
		}
	}

	public void setAddress(String address) {
		if (validateAddress(address)) {
			this.address = address;
		}
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public boolean validateEmployeeId(String employeeId) {
		if (employeeId.matches("T\\d{3}")) {
			return true;
		} else {
			throw new InvalidEmpIdException("Invalid Employee Id.");
		}
	}

	public void setEmployeeId(String employeeId) {
		if (validateEmployeeId(employeeId)) {
			this.employeeId = employeeId;
		}
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		if (validateSubject(subject)) {
			this.subject = subject;
		}
	}

	public int getYearsOfExperience() {
		return yearsOfExperience;
	}

	public boolean validateYearsOfExperience(int yearsOfExperience) {
		if (yearsOfExperience >= 0 && yearsOfExperience <= 35) {
			return true;
		} else {
			System.err.println("Invalid teaching years of experience");
			return false;
		}
	}

	public void setYearsOfExperience(int yearsOfExperience) {
		if (validateYearsOfExperience(yearsOfExperience)) {
			this.yearsOfExperience = yearsOfExperience;
		}
	}

	protected final void calculateSalary() {
		salary = BASE_SALARY + (yearsOfExperience * EXPERIENCE_BONUS);
	}

	public void displayEmployeeInfo() {
		System.out.println("-------------TEACHER INFORMATION-------------");
		System.out.println("NAME: " + name);
		System.out.println("AGE: " + age);
		System.out.println("EMPLOYEE ID: " + employeeId);
		System.out.println("CONTACT NUMBER: " + contactNumber);
		System.out.println("ADDRESS: " + address);
		System.out.println("SUBJECT: " + subject);
		System.out.println("YEAR OF EXP.: " + yearsOfExperience);
		System.out.println("SALARY: " + "$ " + salary);
		System.out.println("=================================================");
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return "Teacher [name=" + name + ", age=" + age + ", contactNumber=" + contactNumber + ", address=" + address
				+ ", employeeId=" + employeeId + ", subject=" + subject + ", yearsOfExperience=" + yearsOfExperience
				+ ", salary=" + salary + "]";
	}

	private boolean getApproval() {
		System.out.println("HR approved request");
		return true;
	}
	
	public boolean updateInformation(String newAddress, String newContactNumber) {
		boolean hrApproval = getApproval();

		if (hrApproval) {
			if (super.updateInformation(newAddress, newContactNumber)) {
				System.out.println("Notifying teacher that info is updated!!!");
				return true;
			}

		} else {
			System.out.println("No approval from HR...");
			return false;
		}
		return false;
	}

	public boolean updateInformation(String newAddress) {
		boolean hrApproval = getApproval();

		if (hrApproval) {
			if (super.updateInformation(newAddress)) {
				System.out.println("Notifying teacher that info is updated!!!");
				return true;
			}

		} else {
			System.out.println("No approval from HR...");
			return false;
		}
		return false;
	}
	
	public boolean updateInformation(String newContactNumber, boolean updateInfo) {
		boolean hrApproval = getApproval();

		if (hrApproval) {
			if (super.updateInformation(newContactNumber,updateInfo)) {
				System.out.println("Notifying teacher that info is updated!!!");
				return true;
			}

		} else {
			System.out.println("No approval from HR...");
			return false;
		}
		return false;
	}
	
}
