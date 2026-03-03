package java_Practice;

public class ConvertoLowercase {

	private static final String Null = null;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "INDia";
		String str1 = "" ;
		for(int i=0;i<str.length();i++) {
			
			char c =str.charAt(i);
			
			if(Character.isUpperCase(c))
				str1= str1+ Character.toLowerCase(c);
			
			else {
				str1= str1+ Character.toUpperCase(c);
			}
			}
		System.out.println("Original String : "+str);
		System.out.println("String is :"+str1);
		

	}

}
