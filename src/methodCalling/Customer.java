package methodCalling;

public class Customer {
	String name;
	int age;

	public void sendMail() {
		System.out.println("send mail");
		System.out.println(name);// tom
		System.out.println(age);// 20
	}

	public static void getMail() {
		System.out.println("get mail");
		Customer obj = new Customer();

		obj.sendMail();

		obj.name = "tom";
		obj.age = 20;

		obj.sendMail();

	}
	public static void main(String[] args) {
		Customer.getMail();
     
		
	}

}
