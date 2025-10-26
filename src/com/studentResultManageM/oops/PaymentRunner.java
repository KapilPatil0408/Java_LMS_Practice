package com.studentResultManageM.oops;

public class PaymentRunner {

	public static void main(String[] args) {

		Payable  payable= new TutionFee(50000,10000,5000);
		payable.processPayment(PaymentMode.CASH);
		payable.calculatePayment();
		payable.generateReceipt();
		System.out.println(payable.getDiscount());
		System.out.println(PaymentMode.CASH);
		System.out.println(PaymentMode.CASH.getDescription());
		
		int index= PaymentMode.CASH.ordinal();
		System.out.println(index);
		
		
//		Payable payable1=  new SportsActivityFee(5000, 3000, 2000, 1000);
//		payable1.calculatePayment();
//		payable1.generateReceipt();
//		System.out.println(payable1.getDiscount());
//
//		
//		Payable payable2= new LibraryFee(500, 200, 100);
//		payable2.calculatePayment();
//		payable2.generateReceipt();
//		
//		Payable payable3=new TransportFee(1000, 12, 500);
//		payable3.calculatePayment();
//		payable3.generateReceipt();
//		System.out.println(payable3.getDiscount());
	}

}
