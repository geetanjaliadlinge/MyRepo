package java_Practice;
//import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedList_Example {

	public static void main(String[] args) {
		
		LinkedList<Integer> I= new LinkedList<>();
		I.add(10);
		I.add(20);
		I.add(30);
		I.add(20);
		I.add(50);
		I.add(20);
		I.add(80);
		
		int count = 0;
		
		for(int i:I) {
			
			System.out.println(i);
			
			if(i==20)
			count++;
			
		}
		
		System.out.println("Count of 20: "+count);
		
	}

}
	
	
