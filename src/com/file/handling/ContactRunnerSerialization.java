package com.file.handling;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class ContactRunnerSerialization {

	public static void main(String[] args) {

		Contact contactOne= new Contact("Kapil", "7028582296", "67567446478");
		try {
			FileOutputStream fo=new FileOutputStream("contact.ser");
			ObjectOutputStream oos= new ObjectOutputStream(fo);
			oos.writeObject(contactOne);
			System.out.println("Contact object is serialized");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(contactOne);

	}

}
