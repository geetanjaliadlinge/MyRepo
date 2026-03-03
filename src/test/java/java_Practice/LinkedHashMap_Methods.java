package java_Practice;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class LinkedHashMap_Methods {

	public static void main(String[] args) {

		LinkedHashMap<Integer, String> h = new LinkedHashMap<Integer, String>();
		h.put(101, "Pooja");
		h.put(102, "Pratiksha");
		h.put(103, "Shubham");
		h.put(104, "Meera");
		h.put(105, "vikram");
		h.put(106, null);
		

		System.out.println(h);
		System.out.println("Key is Present :"+h.containsKey(103));
		System.out.println("Value is Present :"+h.containsValue("Meera"));
		System.out.println("Value :"+h.get(104));
		System.out.println("");
		
		System.out.println("Replaced Value of :" +h.replace(106, "Jyoti"));
		System.out.println("Values after Replacement \n"+h);
		System.out.println("Size of Map :"+ h.size());
		System.out.println("");
		
		System.out.println("Removed the value :"+h.remove(105));
		System.out.println("Values after Removal \n"+h);
		System.out.println("");
		
		System.out.println("Set of Keys :"+h.keySet());
		System.out.println("Set of values :"+h.values());

	}

}
