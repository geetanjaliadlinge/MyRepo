package java_Practice;

abstract class Insurance{
	double Premium=8000;
	double Rider=2000;
	double Discount=200;
	double Total;
	
	/**
	 * This method is used to calculate Total Premium;
	 * 
	 */
	abstract void total();
	}

public class AbstractionEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Total_Insurance i=new Total_Insurance();
		i.total();

	}

}
