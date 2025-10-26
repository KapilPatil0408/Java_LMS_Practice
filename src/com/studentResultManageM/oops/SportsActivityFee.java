package com.studentResultManageM.oops;

public class SportsActivityFee implements Payable {

	private final double equipmentCharges;
	private final double tournamnentFees;
	private final double teamUniformCosts;
	private final double statePlayerDiscount;
	private double finalSportsFees;

	public SportsActivityFee(double equipmentCharges, double tournamnentFees, double teamUniformCosts,
			double statePlayerDiscount) {
		super();
		this.equipmentCharges = equipmentCharges;
		this.tournamnentFees = tournamnentFees;
		this.teamUniformCosts = teamUniformCosts;
		this.statePlayerDiscount = statePlayerDiscount;
	}

	@Override
	public double calculatePayment() {
		finalSportsFees = equipmentCharges + tournamnentFees + teamUniformCosts - statePlayerDiscount;
		return finalSportsFees;
	}


	@Override
	public void generateReceipt() {
		System.out.println("***************** GENERATING SPORT FEES RECEIPT *****************");
		System.out.println("EQUIPMENT CHARGES :" + equipmentCharges);
		System.out.println("TOURNAMENT FEES :" + tournamnentFees);
		System.out.println("TEAM UNIFORM COSTS :" + teamUniformCosts);
		System.out.println("STATE PLAYER DISCOUNT : -"+ statePlayerDiscount);
		System.out.println("TOTAL SPORTS FEES TO PAID :" + finalSportsFees);
		System.out.println("***************** GOOD DAY !!!!*****************");
	}

	@Override
	public double getDiscount() {
		return statePlayerDiscount;
	}

}
