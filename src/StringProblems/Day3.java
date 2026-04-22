package StringProblems;

public class Day3 {

	public static void main(String[] args) {
// 1.Convert String into char array
		String s1="Ranker";
		char[] ch=s1.toCharArray();
		for(char c:ch) {
			System.out.println(c);
		}
//		2.Convert a character array back into a String.
		char[] ch1= {'R','a','n','k','e','r'};
//		Because char[] and String are different types

//      char[] → array of characters
//
//      String → immutable object of class String
//
//      Java cannot automatically convert an array into a String.
//
//     So we must explicitly tell Java:
//
//     “Create a new String object using these characters”
		String s2= new String(ch1);// using constructor
		System.out.println(s2);
		
		
		char[] ch2 = {'J', 'a', 'v', 'a'};
		String str = String.valueOf(ch);

		System.out.println(str);
		
		
		
		
		
	}

}
