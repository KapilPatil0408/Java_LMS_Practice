package com.studentResultManageM.oops;

public class TutionFee implements Payable {

	private final double baseFees;
	private final double scholarshipDeduction;
	private final double earlyPaymentDeduction;
	private double finalFessAmount;

	public TutionFee(double baseFees, double scholarshipDeduction, double earlyPaymentDeduction) {
		super();
		this.baseFees = baseFees;
		this.scholarshipDeduction = scholarshipDeduction;
		this.earlyPaymentDeduction = earlyPaymentDeduction;
	}

	@Override
	public double calculatePayment() {
		finalFessAmount = baseFees - scholarshipDeduction - earlyPaymentDeduction;
		return finalFessAmount;
	}

	@Override
	public void generateReceipt() {
		System.out.println("***************** GENERATE FEES RECEIPT *****************");
		System.out.println("BASE FEES :" + baseFees);
		System.out.println("DEDUTION OFFERED : -" + scholarshipDeduction);
		System.out.println("EARLY DISCOUNT : -" + earlyPaymentDeduction);
		System.out.println("TOTAL FEES TO PAID :" + finalFessAmount);
		System.out.println("***************** GOOD DAY !!!!*****************");
	}

	@Override
	public double getDiscount() {
		return (scholarshipDeduction + earlyPaymentDeduction);
	}

}
