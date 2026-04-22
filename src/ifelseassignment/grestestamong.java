package ifelseassignment;

public class grestestamong {

	public static void main(String[] args) {

		int a=60;
		int b=30;
		int c=90;
		int d=50;
		int e=70;
		if(a>b && a>c && a>d && a>e) {
			System.out.println("a is the gratest:"+a);
		}
		else if(b>c && b>d && b>e) {
			System.out.println("b is the greatest "+b);
		}
		else if(c>d&& c>e) {
			System.out.println("c is the greatest "+c);
		}
		else if(d>e) {
			System.out.println("d is the greatest "+d);
		}
		else {
		  System.out.println("e is the greatest "+e);
		}
	}

}
