package com.studentResultManageM.oops;

import java.io.Serializable;

import com.student.management.system.exceptions.InvalidAddressException;
import com.student.management.system.exceptions.InvalidContactNumberException;

public abstract class Person implements Serializable{
	private static final long serialVersionUID=1L;
	protected String name;
	protected int age;
	protected String contactNumber;
	protected String address;
	private static int personCounter=0;
	

	public Person(String name, int age, String contactNumber, String address) {

		if(validateAddress(address) && validateContactNumber(contactNumber)) {
		this.name = name;
		this.age = age;
		this.contactNumber = contactNumber;
		this.address = address;
		personCounter++;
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
		this.age = age;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	
	private boolean validateAddress(String address) {
		if(address.isEmpty() || address==null) {
			try {
			throw new InvalidAddressException("Address can not be null or empty");
			}catch(InvalidAddressException e) {
				System.err.println(e.getMessage());
				e.printStackTrace();
			}
			return false;
		}else {
			return true;
		}
	}
	
	private boolean validateContactNumber(String contactNumber) {
		if(contactNumber.matches("\\d{10}")) {
			return true;
		}else {
			try {
			throw new InvalidContactNumberException("Contact number needs to be number!");
			} catch(InvalidContactNumberException e) {
				System.err.println(e.getMessage());
				e.printStackTrace();
			}
			return false;
		}
	}
	public void setContactNumber(String contactNumber) {
		if(validateContactNumber(contactNumber)) {
			this.contactNumber = contactNumber;
		}
		
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		if(validateAddress(address)) {
			this.address = address;
		}
	}
	
	protected boolean updateInformation(String newAddress, String newcontactNumber) {
		if(validateAddress(newAddress) && validateContactNumber(newcontactNumber)) {
			this.address=newAddress;
			this.contactNumber=newcontactNumber;
			System.out.println("Updated new Address and contact number");
			return true;
		}else {
			return false;
		}
	}
	
	protected boolean updateInformation(String newAddress) {
		if(validateAddress(newAddress)) {
			this.address=newAddress;
			System.out.println("Updated new Address");
			return true;
		}else {
			return false;
		}
	}
	
	protected boolean updateInformation(String newcontactNumber, boolean update) {
		if( validateContactNumber(newcontactNumber)) {
			this.contactNumber=newcontactNumber;
			System.out.println("Updated new contact number");
			return true;
		}else {
			return false;
		}
	}
	
	public static int getTotalPersonCount(){
		return personCounter;
	}
	
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", contactNumber=" + contactNumber + ", address=" + address
				+ "]";
	}
}
