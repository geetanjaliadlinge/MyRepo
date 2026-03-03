package java_Practice;

public class StringPrograms {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Wakad123";
		int sum=0 , flag=0;
		for(int i=0;i<str.length();i++) {
			
			
			if(Character.isDigit(str.charAt(i))) {
				sum=sum+Integer.parseInt(Character.toString(str.charAt(i)))	;
			}
				
		}
		if(flag==0) {
			
			System.out.println("Sum of Digit : "+sum);
		}
		else
			System.out.println("No Digit Found !");

	}

}
