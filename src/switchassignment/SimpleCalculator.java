package switchassignment;

public class SimpleCalculator {
//Take two numbers and an operator (+, -, *, /) → perform operation using switch.
	
	public static void main(String[] args) {
		int a= 100;
		int b =20;
		char operator='/';
		switch (operator) {
		case '*':
			int c = a*b;
			System.out.println("Multiplication of two numbers is: "+c);
			
			break;
		case '-':
			int d = a-b;
			System.out.println("Subtraction of two numbers is: "+d);
			
			break;
		case '+':
			int e = a+b;
			System.out.println("Addtition of two numbers is: "+e);
		
			break;
		case '/':
			int f = a/b;
			System.out.println("Divide of two numbers is: "+f);
			
			break;

		default:
			break;
		}

	}

}
