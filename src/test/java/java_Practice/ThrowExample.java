package java_Practice;
import java.util.Scanner;
class Withdrow_Money{
	int Current_Balance=1000;
	double  Remaining_Bal;
	double money(double amount) {
		if(amount<=0)
		{
			throw new ArithmeticException("Invalid Amount ! Please enter valid Amount " );
		}
		if(amount>Current_Balance) 
		{
			throw new ArithmeticException("Insufficient Balance ! Please enter Amount less than yout current account balance " );
		}
		else
		{
			
			System.out.println("Transaction Successful");
			
		}
			
		return Remaining_Bal=Current_Balance-amount;
	}
	
}
public class ThrowExample {

	public static void main(String[] args) {
		Withdrow_Money m=new Withdrow_Money();
		Scanner s=new Scanner(System.in);
		System.out.println("Please Enter Amount :");
		
		double amount=s.nextDouble();
		try {
		m.money(amount);
		}catch(ArithmeticException e)
		{
			System.out.println("Error :"+e);
		}
		System.out.println("Please Enter Amount :");
		double amount1=s.nextDouble();
		try {
		m.money(amount1);
		}catch(ArithmeticException e)
		{
			System.out.println("Error :"+e);
		}
		System.out.println("Please Enter Amount :");
		double amount11=s.nextDouble();
		try {
		m.money(amount11);
		}catch(ArithmeticException e)
		{
			System.out.println("Error :"+e);
		}
		s.close();
	}

}
