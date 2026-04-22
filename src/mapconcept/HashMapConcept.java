package mapconcept;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapConcept {

	public static void main(String[] args) {
		
		//Key-Value pair: hashmap
		//HashMap: class
		//it does not maintain the order: no index
		//name:macbook
		//brand:apple
		//stock:Instock
		//price:1000
		//available:true
		
		HashMap<String, Object> dataMap = new HashMap<String, Object>();
		
		dataMap.put("name", "macbook");
		dataMap.put("brand", "apple");
		dataMap.put("stock", "Instocks");
		dataMap.put("price", 1000);
		dataMap.put("available", true);
		
		System.out.println(dataMap);

		String v1 = (String)dataMap.get("name");
		System.out.println(v1);
		
		int p1 = (Integer)dataMap.get("price");
		System.out.println(p1);

		boolean b1 = (Boolean)dataMap.get("available");
		System.out.println(b1);
		
		System.out.println("------------");
		
		//only one null key is allowed but n number of null values are allowed
		//key=null: 1st position: on top
		HashMap<String, Integer> studentMap = new HashMap<String, Integer>();
		studentMap.put("Tom", 90);
		studentMap.put("Peter", 40);
		studentMap.put("Ravi", 50);
		studentMap.put("Pooja", 60);
		studentMap.put("Ravi", 70);
		studentMap.put(null, 10);
		studentMap.put(null, 5);
		studentMap.put("Revathy", null);
		studentMap.put("Sonali", null);
		studentMap.put("Senthil", null);
		
		System.out.println(studentMap.size());
		
		studentMap.remove("Tom");
		
		
		
		System.out.println(studentMap.get("Tom"));
		System.out.println(studentMap.get("Pooja"));
		System.out.println(studentMap.get("Naveen"));//null
		System.out.println(studentMap.get("Ravi"));
		System.out.println(studentMap.get(null));//5
		System.out.println(studentMap.get("Revathy"));
		System.out.println(studentMap.get("Sonali"));
		System.out.println(studentMap.get("Senthil"));
		
		System.out.println(studentMap);

		System.out.println("------------");


		HashMap<String, String> EmpData = new HashMap<String, String>();
		EmpData.put("Naveen", "QA");
		EmpData.put("Sonali", "Dev");
		EmpData.put("Sweta", "Admin");

		System.out.println("------------");
//		HashMap<String, Integer> userMap = new HashMap<String, Integer>();
//		userMap.put("Tom", 100);
//		userMap.put("Sonali", 200);
//		userMap.put("Ravi", 300);
//		userMap.put("Sweta", 400);
//		userMap.put(null, 0);
//		
//		System.out.println(userMap);
		
		//it maintains the insertion order
//		LinkedHashMap<String, Integer> userMap = new LinkedHashMap<String, Integer>();
//
//		userMap.put("Tom", 100);//0
//		userMap.put("Sonali", 200);//1
//		userMap.put("Ravi", 300);//2
//		userMap.put("Sweta", 400);//3
//		userMap.put(null, 0);//4
//		
//		System.out.println(userMap);
		
		//null keys are not allowed in TreeMap
		TreeMap<String, Integer> userMap = new TreeMap<String, Integer>();

		userMap.put("Tom", 100);
		userMap.put("Sonali", 200);
		userMap.put("Ravi", 300);
		userMap.put("Sweta", 400);
		userMap.put("Abhi", 400);
		userMap.put("Senthil", 400);
		
		System.out.println(userMap);
		
		//
		Map<String, Integer> data = new HashMap<String, Integer>();
		data = new LinkedHashMap<String, Integer>();
		data = new TreeMap<String, Integer>();
		
		
		//Set: HashSet unique data: window handler in selenium
		//Map: 
		//ArrayList:
		//Array
	}

}
