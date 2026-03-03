package java_Practice;

import java.util.ArrayList;

public class Collections_ArrayList {

	public static void main(String[] args) {
		
		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);
		System.out.println("Values");
		
		for(Integer i=0;i<a.size();i++) {
		
			System.out.println(a.get(i));
		}
		
		ArrayList<String> s= new ArrayList<>();
		s.add("Priyanka");
		s.add("Pratiksha");
		s.add("Seema");
		s.add("Sanika");
		s.add("Purva");
		
		for(String s1:s) {
			
			System.out.println(s1);
		}
	}	
}
