package java_Practice;

public class String_Immutability {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Hello";
		String s1=" World";
		String s2="Hello";
		
		System.out.println(s);
		System.out.println(s.hashCode());
		
		System.out.println(s2);
		System.out.println(s2.hashCode());
		
		System.out.println(s.concat(" Everyone!!"));
		System.out.println(s.hashCode());
		
		System.out.println(s1=s.concat(s1));
		System.out.println(s1.hashCode());

	}

}
