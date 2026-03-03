package java_Practice;
import java.util.Stack;
public class Stack_Methods {

	public static void main(String[] args) {
		Stack<Integer> s=new Stack<>();
		s.add(100);
		s.add(200);
		s.add(300);
		s.add(400);
		s.add(300);
			
		s.add(3, 500);
		for(int i : s) {
			System.out.println(i);
			
		}
		System.out.println("**************************************************");
		System.out.println("Size of Stack :"+s.size());
		System.out.println("**************************************************");
		System.out.println("Index of 300 :"+s.indexOf(300));
		System.out.println("**************************************************");
		System.out.println(s.removeElement(200));
		System.out.println(s.clone());
		System.out.println(s.contains(400));
		System.out.println("**************************************************");
		System.out.println("First Element: "+s.firstElement());
		System.out.println("Lat Element: "+s.lastElement());
		System.out.println("Remove :"+s.remove(0));
		System.out.println(s.empty());

	}

}
