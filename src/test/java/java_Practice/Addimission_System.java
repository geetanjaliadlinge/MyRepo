package java_Practice;

import java.util.Scanner;

class NotQualified extends Exception {

	public NotQualified(String string) {
		super(string);
		
	}

}

public class Addimission_System {

	static void checkmarks(int marks) throws NotQualified {
		if(marks<40) {
			throw new NotQualified("Sorry..You are Failed"+"\nTry again");
		}
		else if(marks>=40) {
			System.out.println("Congratulations !! You are Passed");
		}
		
	}
	public static void main(String[] args) throws NotQualified{
		Scanner s =new Scanner(System.in);
		System.out.println("Enter Marks :");
		int marks=s.nextInt();
				
		try {
		checkmarks(marks);
		}finally
		{
			System.out.println("");
		}
		
	}

}
