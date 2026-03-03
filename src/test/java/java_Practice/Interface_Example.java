package java_Practice;

interface Fixed_Deposit{
	
	/**
	 * This method is used to calculate Monthly Interest
	 */
	void monthly_Interest();
	/**
	 * This method is used to calculate Yearly Interest
	 */
	void yearly_Interest();
	
}

public class Interface_Example {

	public static void main(String[] args) {
		Fixed_Deposit i=new Impl_of_Interface();
		i.yearly_Interest();
		i.monthly_Interest();

	}

}
