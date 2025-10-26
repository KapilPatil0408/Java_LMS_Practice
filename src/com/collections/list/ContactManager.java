package com.collections.list;

import java.util.ArrayList;
import java.util.List;

public class ContactManager {

	private List<Contact> contactList;

	public ContactManager() {
		contactList = new ArrayList<Contact>();
	}

	public void addContact(Contact contactAdd) {
		if (contactList.add(contactAdd)) {
			System.out.println("Contact Added!! successfully!");
		} else {
			System.err.println("Oops Something went wrong!!!");
		}
	}

	public void showAllContacts() {
		for (Contact data : contactList) {
			System.out.println(data.getName() + "\t" + data.getContactNumber());
		}
	}

	public void searchContact(String nameOrContactNumber) {
		int contactFoundIndex = -1;
		Contact contact;

		for (int index = 0; index < contactList.size(); index++) {
			contact = contactList.get(index);
			if ((contact.getName().equalsIgnoreCase(nameOrContactNumber))
					|| contact.getContactNumber().equalsIgnoreCase(nameOrContactNumber)) {
				contactFoundIndex = index;
				break;
			}
		}
		if (contactFoundIndex == -1) {
			System.err.println("Contact not found!!!");
		} else {
			System.out.println(contactList.get(contactFoundIndex));
		}
	}
	
	public void updateContact(String nameOrContactNumber, Contact updateContactInfo) {
		int contactFoundIndex = -1;
		Contact contact;

		for (int index = 0; index < contactList.size(); index++) {
			contact = contactList.get(index);
			if ((contact.getName().equalsIgnoreCase(nameOrContactNumber))
					|| contact.getContactNumber().equalsIgnoreCase(nameOrContactNumber)) {
				contactFoundIndex = index;
				break;
			}
		}
		if (contactFoundIndex == -1) {
			System.err.println("Contact not found!!!");
		} else {
			contactList.set(contactFoundIndex, updateContactInfo);
			System.out.println("Contact updated successfully!!!");
		}
	}
	
	public void removeContact(String nameOrContactNumber) {
		int contactFoundIndex = -1;
		Contact contact;

		for (int index = 0; index < contactList.size(); index++) {
			contact = contactList.get(index);
			if ((contact.getName().equalsIgnoreCase(nameOrContactNumber))
					|| contact.getContactNumber().equalsIgnoreCase(nameOrContactNumber)) {
				contactFoundIndex = index;
				break;
			}
		}
		if (contactFoundIndex == -1) {
			System.err.println("Contact not found!!!");
		} else {
			contactList.remove(contactFoundIndex);
			System.out.println("Contact Deleted successfully!!!");
		}
	}
}
