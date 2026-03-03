package java_Practice;

public class String_Class_Method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str= "Hello Everyone";
		String str1="Welcome to CodeDisha";
		
		System.out.println(str);
		System.out.println("String in Lowercase :"+str.toLowerCase()); //To convert String to Lowercase
		System.out.println("Char at 6th index :"+str.charAt(6));     //Return char value at specific index
		System.out.println("Comparison :"+str.compareTo(str1));  //Campare two string based on ascii value
		System.out.println("Length of string :"+str.length());		//Returns the length of String

	}

}
