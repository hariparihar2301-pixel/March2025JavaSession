package navJavaSession;

public class SwitchCaseConcept {

	public static void main(String[] args) {
		
		String browser ="  Chrome  ";
		
		switch (browser.toLowerCase().trim()) {   // decision will be taken here then it will move ahead // lowercase handels convert to small and trim removes the space
		case "chrome":
			System.out.println("Launch chrome ");
			break;
		case "Firefox":
			System.out.println("Launch Firefox ");
			break;
		case "Edge":
			System.out.println("Launch Edge ");
			break;
		case "Safari":
			System.out.println("Launch Safari ");
			break;
		case "Hari":
			System.out.println("Launch Hari ");
			break;
		default:
			System.out.println("Please pass the right browser");
			break;
			
			
		
		}
		
		System.out.println("______________");
		int days = 7;
		switch (days) {
		case 1:
			System.out.println("Today is monday");
			break;
		case 2:
			System.out.println("Today is tuesday");
			break;
		case 3:
			System.out.println("Today is wednesday");
			break;
		case 4:
			System.out.println("Today is thursday");
			break;
		case 5:
			System.out.println("Today is friday");
			break;
		case 6:
			System.out.println("Today is saturday");
			break;
		case 7:
			System.out.println("Today is sunday");
			break;
			
			

		default:
			System.out.println("Please pass the right day");
			break;
		}
		
		System.out.println("______________");
		//byte, short, int,char  allowed in switch case
		//long,float,double,boolean is not allowed in switch case -- we will not be using big no in reality
//		long test =10
//		switch (test) {
//		case 1:
//			
//			break;
//
//		default:
//			break;
//		}
		// vowel = a,e,i,o,u
		char ch ='A';
		// char to String
		String alpha =String.valueOf(ch);//'A' ----> "A"
		switch (alpha.toLowerCase()) {
		case"a":
			System.out.println(ch + "  is a vowel");
			break;
		case "i":
			System.out.println(ch + "  is a vowel");
			break;
		case "e":
			System.out.println(ch + "  is a vowel");
			break;
		case "o":
			System.out.println(" a is a vowel");
			break;
		case "u":
			System.out.println(" a is a vowel");
			break;
		

		default:
			System.out.println(ch + "is a consonant");
			break;
		}

		System.out.println("--------------------------");
		char th = 'a';
		switch (th) {
		case 97:// this will be handled as 97 is getting converted to a;
		System.out.println("hiiii");
			
			break;

		default:
			break;
		}
				
	}

}
