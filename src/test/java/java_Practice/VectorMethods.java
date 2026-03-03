package java_Practice;

import java.util.Vector;
public class VectorMethods {
	public static void main(String[] args) {
		
		Vector<Integer> v=new Vector<>();
		v.add(100);
		v.add(200);
		v.add(300);
		v.add(400);
		v.add(300);
				
		for(int i : v) {
			System.out.println(i);
			
		}
		System.out.println("**************************************************");
		Vector<Integer> v1 = new Vector<Integer>();
		v1.add(100);
		v1.add(200);

		v1.addAll(v);

		for (int i = 0; i < v1.size(); i++) {
			System.out.println(v1.get(i));
		}
		System.out.println("**************************************************");
		System.out.println("Size of vector v :"+v.size());
		System.out.println("Size of vector v1 :"+v1.size());
		System.out.println("**************************************************");
		System.out.println("Index of 300 :"+v.indexOf(300));
		System.out.println("**************************************************");
		System.out.println(v1.removeElement(200));
		System.out.println(v1.clone());
		System.out.println(v1.contains(400));
		System.out.println(v1.remove(0));
		System.out.println("**************************************************");
		System.out.println(v1.firstElement());
		System.out.println(v1.lastElement());
		System.out.println(v1.remove(0));


		
		
	}

}
