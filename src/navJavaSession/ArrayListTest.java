package navJavaSession;

import java.util.ArrayList;

public class ArrayListTest {

	public static void main(String[] args) {
		
			//default capacity = vc = 10
			ArrayList<Integer> marksList = new ArrayList<Integer>();//vc=10, pc=0
			
			System.out.println(marksList.size());
			
//			marksList.add(100);
//			marksList.add(200);

			ArrayList<String> empList = new ArrayList<String>();//vc=10, pc=0
			empList.add("Tom");
			empList.add("Peter");
			empList.add("Ravi");
			empList.add("Pooja");
			//pc=4, vc=6
			
			//
			ArrayList<Integer> mList = new ArrayList<Integer>(20);//vc=20, pc=0
			//0 to 19: All filled
			//vc=0, pc=20
			//add one more value
			//LF=pc/2 => 20/2 = 10

			//
			ArrayList<Integer> pList = new ArrayList<Integer>(5);//vc=5, pc=0
			//0 to 4: all filled
			//vc=0, pc=5
			//add one more value
			//vc=pc/2=>5/2=>2
			
			System.out.println("---------");
			ArrayList<String> stList = new ArrayList<String>();//vc=10, pc=0
			stList.add("Tom");//0
			stList.add("Peter");//1
			stList.add("Ravi");//2
			stList.add("Pooja");//3
			stList.add("Ashwini");//4
			stList.add("Anjani");//5
			
			
			stList.remove("Pooja");
			stList.add(3, "Harshita");
			
			System.out.println(stList);
			stList.add(3, "Pooja");
			System.out.println(stList);

			
			
			
//			System.out.println(stList.size());//6
//			System.out.println(stList);
//			stList.remove(2);
//			System.out.println(stList);
//			System.out.println(stList.size());//5
//			
//			stList.remove("Pooja");
//			System.out.println(stList);
//			System.out.println(stList.size());//5
	//
//			
//			stList.set(0, "Naveen");//replace
//			System.out.println(stList);
//			System.out.println(stList.size());//5
			
//			stList.add(0, "Naveen");//add
//			System.out.println(stList);
			
			
			//
			ArrayList<Integer> numList = new ArrayList<Integer>();//vc=10, pc=0
			
			numList.add(1);//0
			numList.add(2);//1
			numList.add(3);//2
			numList.add(4);//3
			
			numList.removeAll(numList);
			System.out.println(numList.size());
			
			
//			
//			//numList.remove(6);
	//
//			numList.remove((Integer)20);
//			System.out.println(numList);

			
//			numList.remove(3);
//			System.out.println(numList);

//			for(int i=0; i<=50; i++) {
//				numList.add(i, i+1);
//			}
	//
//			System.out.println(numList);
	}

}
