package java_Practice;
class Calculation{
	int x=10,y=20;
	int Result,Addition;
	
	void addition() {
		Result=x+y;
		System.out.println("Addition :"+Result);
	}
}
class My_Calculation extends Calculation{
	
	void add() {
	int z=30;
	int Addition=x+y+z;
	System.out.println("Addition :"+Addition);
	}
}
public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		My_Calculation c=new My_Calculation();
		c.addition();
		c.add();;

	}

}
