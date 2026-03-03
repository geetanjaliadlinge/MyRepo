package java_Practice;

public class Impl_of_Interface implements Fixed_Deposit{
	double Principal_Amount;
	double Rate;
	int time;
	@Override
	public void monthly_Interest() {
		double Amount=(100000*7*1)/100;
		double Monthly_Interest= Amount/12;
		System.out.println("Monthly Interest :"+Monthly_Interest);
	
	}

	@Override
	public void yearly_Interest() {
		double Amount=(100000*7*1)/100;
		System.out.println("Yearly Interest :"+Amount);
		
	}
	public static void main(String[] args) {
		
	}
	
}

