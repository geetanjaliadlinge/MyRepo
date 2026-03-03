package java_Practice;

import java.util.*;
import java.util.Arrays;

public class ConsecutiveNumber {

	public static void main(String[] args) {
		
		List<Integer> l=Arrays.asList(1,2,3,10,23,9,22,34,100,3,4,10);
		
		for(int i=0;i<l.size();i++) {
			if(i==l.size()-1)
				break;
			if((l.get(i)+1)==(l.get(i+1))) {
				System.out.println(l.get(i)+"\t");
				
			}
			else{
				System.out.println(l.get(i)+"\t");
			}
		}

	}

}
