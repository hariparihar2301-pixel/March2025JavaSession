package arrayassignment;

import java.util.Arrays;

public class BasicArrayQus {

	public static void main(String[] args) {
    int [] a= new int [5];
       a[0]= 10;
       a[1]= 20;
       a[2]= 30;
       a[3]= 40;
       a[4]= 50;
       System.out.println(a.length);//Find the length of an array.
       System.out.println(Arrays.toString(a));// prints the entire array in a readable format. [10, 20, 30, 40, 50]
       
       int[] b = {80,90,100}; // array literals
       System.out.println(Arrays.toString(b));
       // print via for each
       
       for (int e:a) 
       {
    	   System.out.println(e);
       }
       
       //Print array elements in reverse order
       for (int i=2; i>=0; i--) 
       {
    	   System.out.println(b[i]);
       }
       
       // to add all array elemnets
        int  sum =0;
        for (int i=0;i<=b.length-1;i++)
        	sum = b[i]+sum;
        System.out.println(sum);
	}

}
