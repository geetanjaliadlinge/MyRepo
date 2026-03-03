package java_Practice;

public class Super_Keyword {

	public static void main(String[] args) {
		Class_B b=new Class_B(50);
		b.division();
	}
}
class Class_A{
	int a=10;
	int b=20;
	int c;
	
	Class_A(){
		System.out.println("This is Default Constructor");
	}
	public void multiplication() {
		c=a*b;
		System.out.println("Multiplication: "+c);
	}
}
class Class_B extends Class_A{
	int a=20;
	int b=40;
	int c;
	
	Class_B(int a){
		
		System.out.println("This is Parametrized Constructor");
	}
	public void division() {
		c=b/a;
		System.out.println("Division: "+c);
	}
	
}
