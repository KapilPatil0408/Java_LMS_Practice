package com.studentResultManageM.oops;

public class TransportFee implements Payable{
	
	private double baseFee;
	private double months;
	private double siblingDiscount;
	private double finalTransportFee;

	public TransportFee(double baseFee, double months, double siblingDiscount) {
		super();
		this.baseFee = baseFee;
		this.months = months;
		this.siblingDiscount = siblingDiscount;
	}

	@Override
	public double calculatePayment() {
		finalTransportFee= (baseFee*months)-siblingDiscount;
		return finalTransportFee;
	}

	@Override
	public void generateReceipt() {
		System.out.println("***************** GENERATING TRANSPORT FEES RECEIPT *****************");
		System.out.println("BASE FEE :" + baseFee);
		System.out.println("MONTHS :" + months);
		System.out.println("DISCOUNT : -" + siblingDiscount);
		System.out.println("FINAL TRANSPORT FEE :"+ finalTransportFee);
		System.out.println("***************** GOOD DAY !!!!*****************");
		
	}

	@Override
	public double getDiscount() {
		return siblingDiscount;
	}

}
