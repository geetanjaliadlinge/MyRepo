package javapractices;
import java.util.Collections;
import java.util.LinkedList;
public class Maximun_Age {

	public static void main(String[] args) {
		
		LinkedList<Integer> hm = new LinkedList<Integer>();
		
		hm.add(23);
		hm.add(56);
		hm.add(32);
		hm.add(35);
		System.out.println(hm);
		System.out.println(Collections.max(hm));
		Collections.sort(hm);
		 int index = Collections.binarySearch(hm, 35);

	        // Printing the position of the target
	        System.out.println("Element is found at index : "
	                           + index);  	
	        
	     for(Integer i=0; i<hm.size(); i++) {
	    	 System.out.println("Element at index "+i+ " is: " +hm.get(i));
	    	 
	     }
		 
        
	}
 
}

