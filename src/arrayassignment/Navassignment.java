package arrayassignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Navassignment {

	public static void main(String[] args) {
     ArrayList<String> Colour= new ArrayList<String>();
     Colour.add("Red");
     Colour.add("Blue");
     Colour.add("Yellow");
     Colour.add("Green");
     //System.out.println(Arrays.toString(Colour)); this will not give output bcoz this method works for only arrays not arraylist
     
     System.out.println(Colour);
     Colour.set(0,"Pink");
     Colour.set(3,"White"); // remove the previous ibdex data and update with the new
     Colour.add(0,"magneta");// add new on index 0
     Colour.add(3,"black");
     
     System.out.println(Colour);
     
     if (Colour.contains("White")) {
    	 System.out.println("Element present is White");
     }
     
     else {
    	 System.out.println("Element not present");
     }
     
     Collections.reverse(Colour); // to reverse a arraylist
     

     
	}

}
