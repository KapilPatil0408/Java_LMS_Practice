package com.inheritance;

public class B extends A{

	int x=40;
	public B(int x, int y) {
		super(x, y);
	}

	public void add() {
		int x=80;
		int y=70;
		//System.out.println(x+y);
	//	System.out.println(this.x+y);
		System.out.println(super.x+y);

	}
}
