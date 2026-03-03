package java_Practice;

public class Wraper_Class_Example {

	public static void main(String[] args) {
		
		int a = 10;
		Integer b=a; //Autoboxing
			 
		System.out.println("Primitive value:"+a);
		System.out.println("Wraper valie:"+b);

		Integer c=20;
		int d= c;  //Unboxing
		
		System.out.println("Primitive value:"+d);
		System.out.println("Wraper value:"+c);
		
		System.out.println("Sum of two Numbers:" +Integer.sum(a, d));
		System.out.println("Hashcode: "+Integer.hashCode(a));
		System.out.println("Greater Number:"+Integer.max(a, d));
		System.out.println("Smaller Number:"+Integer.min(a, d));
		
		
	}

}
