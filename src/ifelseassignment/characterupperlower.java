package ifelseassignment;

public class characterupperlower {
//Write a program to check whether a character is uppercase, lowercase, digit, or special symbol.
	
	public static void main(String[] args) {
		char ch ='?';
		if (ch>='A' &&ch<='Z') {
			System.out.println("Charcter is uppercase: "+ch);
		}
		else if (ch>='a'&& ch<='z') {
			System.out.println("charcter is lowercase: "+ch);
		}
		else if (ch>='0'&& ch<='9') {
			System.out.println("character is a digit: "+ch);
		}
		else {
			System.out.println("it is a special symbol: "+ch);
		}
	}

}
