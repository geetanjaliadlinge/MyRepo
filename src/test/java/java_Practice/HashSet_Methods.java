package java_Practice;
import java.util.Iterator;
import java.util.TreeSet;
public class HashSet_Methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<Integer> t= new TreeSet<>();
		
		t.add(100);
		t.add(200);
		t.add(300);
		t.add(500);
		t.add(100);
		
		Iterator<Integer> I = t.iterator();
		
		while(I.hasNext()) {
			 System.out.println(I.next());
		}
		 
		System.out.println("Size :"+t.size());
		System.out.println("Remove :"+t.remove(300));
		System.out.println("Contains 300 :"+t.contains(100));
		
	}

}
