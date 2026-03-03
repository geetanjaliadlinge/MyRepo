package java_Practice;

class Student{
	
	void student(int stud_id,String Name) {
		System.out.println("Student ID :"+stud_id );
		System.out.println("Student Name :"+Name);
	}
	void student(String Branch,float Marks) {
		System.out.println("Branch :"+Branch);
		System.out.println("Marks :"+Marks);
	}
}
public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student();
		s.student(1, "Samarth");
		s.student("CSE",76.4f);
		System.out.println("");
		s.student(2, "Pratiksha");
		s.student("Mechanical", 87.67f);
		
	}

}
