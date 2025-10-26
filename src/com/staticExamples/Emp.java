package com.staticExamples;

public class Emp {

	private String name;
	public static String companyName;
	
	static{
		// Early Initialization of static variables
		// Initialize the static variables
		companyName="Infosys";
		// Resources that needs to be initialized during the class loaded time!
		// e.g. To setup logger, DB Connectivity, reading properties file
	}

	public Emp(String name) {
		super();
		this.name = name;
		companyName="Accenture";
	}
}
