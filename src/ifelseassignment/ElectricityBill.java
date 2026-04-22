package ifelseassignment;

public class ElectricityBill {
////Write a program to calculate electricity bill based on the following:
//
//Up to 100 units: ₹1.5/unit
//
//101–200 units: ₹2/unit
//
//Above 200 units: ₹3/unit
	public static void main(String[] args) {
		int unit =330;
	    if(unit<=100) {
	    	double Bill = unit*1.5;
	    	System.out.println("Your Electricity bill is; "+Bill);
	    }
	    else if(unit>=101 && unit<=200) {
	    	int Bill = unit*2;
	    	System.out.println("Your Electricity bill is; "+Bill);
	    }
	    else {
	    	int Bill = unit*3;
	    	System.out.println("Your Electricity bill is; "+Bill);
	    }
	}

}
