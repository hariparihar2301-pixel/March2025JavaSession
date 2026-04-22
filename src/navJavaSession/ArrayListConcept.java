package navJavaSession;

import java.util.ArrayList;

public class ArrayListConcept {

	public static void main(String[] args) {
		//ArrayList -- default class with methods
				//dynamic array -- maintains the order --index based arraylist
				
				//ArrayList is a raw type.
				ArrayList ar = new ArrayList();
				System.out.println(ar.size());//0

				ar.add(100);//0
				ar.add("naveen");//1
				
				System.out.println(ar.size());//2
				
				ar.add('A');//2
				ar.add(true);//3
				ar.add(500);//4
				
				System.out.println(ar.size());//5
				
				ar.add(12.33); //5
				
				System.out.println(ar.size());//6

//				ar.remove(5);
//				
//				System.out.println(ar.size());//5
				
				System.out.println(ar);

				System.out.println(ar.get(0));
				System.out.println(ar.get(5));
				//System.out.println(ar.get(6));//IndexOutOfBoundsException
				//System.out.println(ar.get(-1));

				//print all the value from arraylist: iterate the arraylist: using for loop:
				//index for loop:
				for(int i=0; i<ar.size(); i++) {
					System.out.println(ar.get(i));//100 200 300 400 500 12.33
				}

				//for each loop:
				
					
					
				//ArrayList with Generics: <DataType -- non primitive>
				
				ArrayList<Integer> marksList = new ArrayList<Integer>();
				
				marksList.add(100);
				marksList.add(200);
				
				for(Integer e : marksList) {
					System.out.println(e);
				}
				
					
				ArrayList<Byte> bList = new ArrayList<Byte>();
				ArrayList<Short> sList = new ArrayList<Short>();

				System.out.println("--------------");
				ArrayList<Double> dList = new ArrayList<Double>();

				dList.add(12.33);//0
				dList.add(23.44);//1
				dList.add(100.0);//2
				System.out.println(dList.size());
				System.out.println(dList);
				
				System.out.println("--------------");
				ArrayList<String> empList = new ArrayList<String>();
				empList.add("Tom");
				empList.add("Peter");
				empList.add("Ravi");
				empList.add("Pooja");
				
				System.out.println(empList.size());
				System.out.println(empList);
				
				//for each :
				for(String e: empList) {
					System.out.println(e);
				}
				
				System.out.println("-------------");
				//empdata: name, age, salary, gender, isActive
				ArrayList<Object> empDataList = new ArrayList<Object>();
				empDataList.add("Tom");//0
				empDataList.add(30);//1
				empDataList.add(34.33);//2
				empDataList.add('m');//3
				empDataList.add(true);//4
				
				System.out.println(empDataList.size());
				System.out.println(empDataList);
					
				for(Object e : empDataList)	{
					System.out.println(e);
				}
	}

}
