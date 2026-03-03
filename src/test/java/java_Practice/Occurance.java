package java_Practice;

public class Occurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "This is India"; 
		int count=0;
		
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)=='i'|| str.charAt(i)=='I') {
				
				
				count++;
			}
			
		}
		System.out.println("The Count of 'i' in string is :"+count );

	}

}
