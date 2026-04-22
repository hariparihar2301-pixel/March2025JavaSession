package StringProblems;

public class Day1 {

	public static void main(String[] args) {

		// 1.Print each character of a string

//		String st ="HARI";
////        System.out.println(st.charAt(0));
////        System.out.println(st.charAt(1));
////        System.out.println(st.charAt(2));
////        System.out.println(st.charAt(3));
//		for (int i =0; i<st.length();i++) {
//			
//			System.out.println(st.charAt(i));
//		}

//		// 2.to print String using char array
//			String str = "Value";
//			char[]  Chr=str.toCharArray();
//			for (char e:Chr) {
//				System.out.println(e);
//			}
		
		//3.Compare two strings using equals().
		String s1= "Times";
		String s2= "times";
		if(s1.equals(s2)) {
			System.out.println(" Both Strings are equal");
			
		}
		else {
			System.out.println("String does not match");
		}
		
		//4.Compare two strings using equalsIgnoreCase().
		if(s1.equalsIgnoreCase(s2)) {
			System.out.println(" Both Strings are equal");
			
		}
		else {
			System.out.println("String does not match");
		}
		
		//5.Compare two strings without using equals().
		String s3= "Times";
		String s4= "times";
		if(s3==s4) {
			System.out.println(" Both Strings are equal");
			
		}
		else {
			System.out.println("String does not match");
		}
		
		
	}
//	         
}
