package com.collections.list;

import java.util.ArrayList;

public class ContactRunner2 {

	public static void main(String[] args) {

		ContactManager contactManager= new ContactManager();
		contactManager.addContact(new Contact("Kapil", "7028582296"));
		contactManager.addContact(new Contact("Kunal", "9922216768"));
		contactManager.showAllContacts();
		contactManager.searchContact("9922216768");
		contactManager.updateContact("Kapil", new Contact("Kapil Patil", "7028582200"));
		contactManager.showAllContacts();
		contactManager.removeContact("Kunal");
		contactManager.showAllContacts();
	}
}
