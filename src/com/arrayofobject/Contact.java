package com.arrayofobject;

public class Contact {

	private String name;
	private String contactNumber;

	public Contact(String name, String contactNumber) {
		super();
		if (validateContactNumber(contactNumber) && validateName(name)) {
			this.name = name;
			this.contactNumber = contactNumber;
		}
	}

	private boolean validateName(String name) {
		if (name.matches("[a-zA-Z\\s]+")) {
			return true;
		} else if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Name can not be null or empty");
		} else {
			throw new IllegalArgumentException("Name can have only aplhabates");
		}
	}

	private boolean validateContactNumber(String contactNumber) {
		if (contactNumber.matches("\\d+") && contactNumber.length() == 10) {
			return true;
		} else if (contactNumber == null || contactNumber.trim().isEmpty()) {
			throw new IllegalArgumentException("contact number can not be null or empty");
		} else {
			throw new IllegalArgumentException("contact number can have only 10 digit number");
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (validateName(name)) {
			this.name = name;
		}
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		if (validateContactNumber(contactNumber)) {
			this.contactNumber = contactNumber;
		}
	}

	@Override
	public String toString() {
		return "Contact [name=" + name + ", contactNumber=" + contactNumber + "]";
	}

}
