package methodCalling;

public class Browser {
	public void m1() {
		int p = 20;
		System.out.println("m1 method");
		m2();
	}

	public void m2() {
		String n = "test";
		System.out.println("m2 method");
		m3();
	}

	public void m3() {
		System.out.println("m3 method");
		//m1();
	}
	public static void main(String[] args) {
		int a = 10;//local var
		System.out.println("main method");
		Browser obj = new Browser();
		obj.m1();
	}

}
