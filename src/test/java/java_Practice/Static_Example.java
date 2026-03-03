package java_Practice;

public class Static_Example {

	public static void main(String[] args) {
		StaticUse s=new StaticUse();
		s.areaofCircle(15);
		System.out.println("Area of circle is: "+s.Area);
	}
}
class StaticUse{
	double Area;
	int r;
	static double pie=3.14;
	
	void areaofCircle(int r) {
		Area=pie*r*r;
			
	}
	
}
