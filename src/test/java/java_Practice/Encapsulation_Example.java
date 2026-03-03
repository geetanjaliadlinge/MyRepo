package java_Practice;

class Working_Employee{
	private int Emp_Id;
	private String Name;
	
	public int setEmp_Id(int i) {
		return Emp_Id=i;
	}
	
	public int getEmp_Id() {
	    return Emp_Id;
	}
	
	public String setName(String s) {
		return Name=s;
	}
	public String getName() {
		return Name;
	}
		
}
public class Encapsulation_Example {

	public static void main(String[] args) {
		
		Working_Employee e=new Working_Employee();
		e.setEmp_Id(101);
		e.setName("Pratiksha");
				
		System.out.println("Emp Id :"+e.getEmp_Id());
		System.out.println("Emp Name :"+e.getName());
	}

}
