package com.cal;

public class CalculatorApp {

	public static void main(String[] args) {

		double number1, number2;
		number1 = 10;
		number2 = 5;
		double result;
		result = calculateSum(number1,number2);
		System.out.println(result);

		result=calculateSubOfTwoNumber(number1, number2);
		System.out.println(result);

		result= calculateDivisionOfNumbers(number1, number2);
		System.out.println(result);

		result=calculateMultiplication(number1, number2);
		System.out.println(result);
	}

	public static double calculateMultiplication(double number1, double number2) {
		double result;
		result = number1 * number2;
		return result;
	}

	public static double calculateDivisionOfNumbers(double number1, double number2) {
		double result;
		result = number1 / number2;
		return result;
	}

	public static double calculateSubOfTwoNumber(double number1, double number2) {
		double result;
		result = number1 - number2;
		return result;
	}

	public static double calculateSum(double number1, double number2) {
		double result = number1 + number2;
		return result;
	}

}
