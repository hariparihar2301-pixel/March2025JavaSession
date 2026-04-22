package methodCalling;

public class Testing {
	public void m1(Testing g1) {
		System.out.println("m1 method");

		Testing.t1(g1);//// call by reference
	}

	public void m2() {
		System.out.println("m2 method");

	}

	public void m3() {
		System.out.println("m3 method");
	}

	public static void t1(Testing p1) {
		System.out.println("t1 method");
		Testing.t2(p1);// call by reference
	}

	public static void t2(Testing ob) {
		System.out.println("t2 method");
		ob.m3();
	}

	public static void t3() {
		System.out.println("t3 method");

	}
	public static void main(String[] args) {
		
		Testing obj = new Testing();
		obj.m1(obj);// call by reference

		
		//S --> S: no object creation: call it using class name/directly
		//NS --> NS: direct calling
		//NS --> S: no object creation: call it using class name/directly
		//S --> NS: Create the object/ use call by reference
	}

}
