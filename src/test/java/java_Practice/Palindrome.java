package java_Practice;

public class Palindrome {

	public static void main(String[] args) {
		
		String s = "171";

        int n = s.length();
        String r = "";
        System.out.println("Number: "+s);
        for (int i = n - 1; i >= 0; i--) {
            
        	r = r + s.charAt(i);
        	
        }

            System.out.println("Reverse Number: " + r);

        if (s.equals(r))
        	
            System.out.println("Palindrome");
        
        else
        	
            System.out.println("Not-Palindrome");
    
	}

}
