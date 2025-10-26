package com.studentResultManageM.oops;

public interface Payable {

	public abstract double calculatePayment();

	public abstract void generateReceipt();

	public abstract double getDiscount();

	public default boolean processPayment(String paymentMode) {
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

	public default boolean processPayment(PaymentMode paymentMode) {
		if (paymentMode == PaymentMode.CASH || paymentMode == PaymentMode.CREDIT || paymentMode == PaymentMode.UPI) {
			System.out.println("Payment is processing");
			System.out.println("Payment successful with "+paymentMode);
			return true;
		} else {
			System.err.println("Something went wrong!!!");
			return false;
		}
	}

}
