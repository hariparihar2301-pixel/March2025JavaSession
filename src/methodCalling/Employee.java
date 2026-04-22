package methodCalling;

public class Employee {
	
	String name;
	int age;
	
	public void sendMail() {
		System.out.println("send mail method");
		
	}
	
	public static void getMail(Employee e2) {
		System.out.println("send mail method");
        e2.sendMail(); // if we want to call send mail method in the inside get email // call by reference
        
        System.out.println(e2.name);
		System.out.println(e2.age);
		
		e2.name = "Peter";
		e2.age = 30;
	}
	
	
	
	

	public static void main(String[] args) {
		Employee e1 = new Employee();
		
		Employee.getMail(e1);
		e1.name = "Tom";
		e1.age = 20;
		
		System.out.println(e1.name);
		System.out.println(e1.age);

	}

}
