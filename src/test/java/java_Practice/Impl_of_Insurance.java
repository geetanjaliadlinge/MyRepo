package java_Practice;

class Total_Insurance extends Insurance{

	@Override
	void total() {
		Total=((Premium+Rider) -Discount);
		System.out.println("Total Premium is :"+Total);
	}
	
}
public class Impl_of_Insurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}

}
