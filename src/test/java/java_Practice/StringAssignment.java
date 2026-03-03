package java_Practice;

public class StringAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="KolHApur";
		int count=0;
		
		for(int i=0;i<str.length();i++) {
			
			if(Character.isUpperCase(str.charAt(i)))
			{
				count++;
			}
	
		}
			System.out.println("Uppercase Letters are : "+count);
				

	}

}
