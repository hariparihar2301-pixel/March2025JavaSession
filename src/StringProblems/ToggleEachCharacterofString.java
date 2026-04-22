package StringProblems;

public class ToggleEachCharacterofString {

	public static void main(String[] args) {
     String str="ABcDeF123@";
     StringBuilder result = new StringBuilder();
     
     
	 for(int i=0;i<str.length();i++) {
		 char ch = str.charAt(i);
		 
		 if (Character.isUpperCase(ch)){
			 ch = Character.toLowerCase(ch);
		 }
		  else if (Character.isLowerCase(ch)){
			  ch= Character.toUpperCase(ch);
		  }
		  result.append(ch);
		  
	 }
	 
	 System.out.println(result.toString());
	 }
   

     
     
	}


