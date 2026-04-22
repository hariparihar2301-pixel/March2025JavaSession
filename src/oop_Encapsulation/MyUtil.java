package oop_Encapsulation;

public class MyUtil {

	public static void main(String[] args)
	{
    // TestUtil obj = new TestUtil(); // object cannot  be created because coinstructor is private in TestUtil Class
//we can give example as this as example that java is not 100 percent object orinted because here without creating object we are calling methods and variables
		
    TestUtil.launchurl();
    
    System.out.println(TestUtil.DEFAULT_TIME);
	}

}
