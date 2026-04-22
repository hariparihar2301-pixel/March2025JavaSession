package ifelseassignment;

public class PositiveAndNegative {

	public static void main(String[] args) {
		
		//Write a program to find whether a given number is positive and even, positive and odd, or negative.
		byte num =-4;
		if (num>0&& num%2==0) {
			System.out.println("Number is positive and even");
		}
		else if (num>0 && num%2==1) {
			System.out.println("Number is positve and odd");
		}
		else {
			System.out.println(" Number is negative");
		}
		

	}

}
