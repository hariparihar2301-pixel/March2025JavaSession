package StringProblems;

public class Day2 {

	public static void main(String[] args) {
		// 1.Split a sentence into words.
		String s1 = "Value is java";
		String[] words = s1.split("");

		for (int i = 0; i < words.length; i++) {
			System.out.println(words[i]);
		}

		// 2.Split a string based on a special character.
		String s2 = "hari@gmail.com@value@raj";
		String[] sep = s2.split("@");

		for (String e : sep) {
			System.out.println(e);
		}

		// 3.Remove all spaces from a string.
		String s3 = "  Value to be done  ";
		System.out.println(s3.replace(" ", ""));

		// 4.Remove spaces from string trailing
		String s4 = "   rockstar friend    ";
		System.out.println(s4.trim());
		
		//5. Uppercase and lowercase
		String s5="SeLeNiUm123";
		System.out.println(s5.toUpperCase());
		System.out.println(s5.toLowerCase());

	}

}
