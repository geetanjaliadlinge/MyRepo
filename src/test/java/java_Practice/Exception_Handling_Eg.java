
package java_Practice;

public class Exception_Handling_Eg {

	public static void main(String[] args) {
					
		int arr[]= {10,20,30,20,40,50,20,60,20,70,20};
		int count=0;
		try {
			
			for(int i=0;i<=arr.length;i++) {
			
				if(arr[i]==20) {
					
					count++;
				}
			}
			
		} catch (Exception e) {
			System.out.println("Error : " +e);
		}
		finally {
			System.out.println("Array Index Out of Bounds for length 11");
		}
		
			System.out.println("Count of 20 :" +count);
	}

}
