package com.studentResultManageM.oops;

public class LibraryFee implements Payable {

	private double basicSubscriptionFee;
	private double additionalBookCharges;
	private double lateReturnPenalties;
	private double finalLibraryFee;

	public LibraryFee(double basicSubscriptionFee, double additionalBookCharges, double lateReturnPenalties) {
		super();
		this.basicSubscriptionFee = basicSubscriptionFee;
		this.additionalBookCharges = additionalBookCharges;
		this.lateReturnPenalties = lateReturnPenalties;
	}

	@Override
	public double calculatePayment() {
		finalLibraryFee = basicSubscriptionFee + additionalBookCharges + lateReturnPenalties;
		return finalLibraryFee;
	}

	@Override
	public boolean processPayment(String paymentMode) {
		if (paymentMode.equalsIgnoreCase("CASH") || paymentMode.equalsIgnoreCase("CARD")
				|| paymentMode.equalsIgnoreCase("UPI")) {
			System.out.println("Payment is processing");
			System.out.println("Payment successful");
			return true;
		} else {
			System.err.println("Something went wrong!!!");
			return false;
		}
	}

	@Override
	public void generateReceipt() {
		System.out.println("***************** GENERATING LIBRARY FEES RECEIPT *****************");
		System.out.println("BASE SUBSCRIPTION FEE :" + basicSubscriptionFee);
		System.out.println("ADDITIONAL BOOK CHARGES :" + additionalBookCharges);
		System.out.println("LATE RETURN PENALTIES : +" + lateReturnPenalties);
		System.out.println("TOTAL LIBRARY FEES TO PAID :" + finalLibraryFee);
		System.out.println("***************** GOOD DAY !!!!*****************");

	}

	@Override
	public double getDiscount() {
		return 0;
	}

}
