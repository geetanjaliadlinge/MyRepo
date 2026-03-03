package java_Practice;

public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str= "SANgoLa";
		char c=0;
		
		for(int i=0;i<str.length();i++) {
			
			if(Character.isLowerCase(str.charAt(i))) {
				c++;
			}
		}
		System.out.println(+c);
	}

}
