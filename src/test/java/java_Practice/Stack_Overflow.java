package java_Practice;

class Cal{
	int a=10;
	int b=20;
	int c;
void addition() {
	c=a+b;
	System.out.println("Addition :"+c);
	addition();
	}
}
public class Stack_Overflow {

	public static void main(String[] args) {
		
		Cal C=new Cal();
		C.addition();
	}
}
