package java_Practice;

import java.util.ArrayList;

public class ReverseString {

	public static void main(String[] args) {

		ArrayList<String> s= new ArrayList<>();
		s.add("Krishna");
		s.add("Ganga");
		s.add("Koyana");
		s.add("Yamuna");
		s.add("Bhima");
		
			for(String s1:s) {
					
				if(s1=="Koyana") {
				
					String r = "";

					for (int i = 0; i < s1.length(); i++){
		        	
						r = s1.charAt(i)+ r ; 
					}
						System.out.println(r);
				}else
					System.out.println(s1);
			
			}	
					
	}
	
}
