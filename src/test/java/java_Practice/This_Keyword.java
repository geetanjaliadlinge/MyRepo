package java_Practice;

public class This_Keyword {
	
	int a,b,c;
	
	This_Keyword(int a,int b){
		this.a=a;
		this.b=b;
		c=b-a;
		System.out.println("This is Parametrized Constructor");
	}
	void method() {
		System.out.println("Substraction :"+this.c);
		
	}
	public static void main(String[] args) {
		
		This_Keyword th=new This_Keyword(20,30);
		th.method();
	}
}
