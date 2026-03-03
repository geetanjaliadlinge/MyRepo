package java_Practice;

import java.util.Scanner;

public class Throws__Example { 
   
	public static void main(String[] args) throws Exception {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter 1st number :");
		int x=s.nextInt();
		System.out.println("Enter 2nd number :");
		int y=s.nextInt();
		int Result = 0;
		try {
			Result=x/y;
		 if(y == 0) {
	         throw new Exception("second argument cannot be zero.");
	      }
		}catch(Exception e) {
			System.out.println("Error :" +e);
		}   
		System.out.println("Division :"+Result);
	
	}
	
}
