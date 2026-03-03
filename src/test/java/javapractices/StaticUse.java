package javapractices;

public class StaticUse {
	
	static int a=10;
	static int b;
	static{
		
		System.out.println("Static Block"); 
		b=a*2;
				
	}
	public static void main(String[] args) {
		
		System.out.println("Value of a :"+a);
		System.out.println("Value of b :"+b);
	}
}

