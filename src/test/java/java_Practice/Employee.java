package java_Practice;

import java_Practice.students.*;

class Emp{
	void Department(int Emp_id,String Name) {
		System.out.println("Employee working in HR Department");
		System.out.println("Emp_ID :"+Emp_id +"\nName :"+Name);
		
	}
}
class Senior_Emp extends Emp{
	
	void Department(int Emp_id,String Name) {
		System.out.println("Employee working in Manager Department");
		System.out.println("Emp_ID :"+Emp_id +"\nName :"+Name);	
	}
}

public class Employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Emp e;
		e= new Emp();
		e= new Senior_Emp();
		EmpAddress e1=new EmpAddress();
		e.Department(101, "Swara");
		e1.address();
		System.out.println("");
		
		e.Department(102, "Avadhoot");
		e1.address1();

	}

}
