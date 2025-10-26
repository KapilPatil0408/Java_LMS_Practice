package com.studentResultManageM.oops;

public enum PaymentMode {

	CASH("Payment via cash"), 
	UPI("Payment via GPay"),
	CREDIT("Payment via card");
	
	private String description;

	private PaymentMode(String description){
		this.description=description;
	}

	public String getDescription() {
		return description;
	}

}
