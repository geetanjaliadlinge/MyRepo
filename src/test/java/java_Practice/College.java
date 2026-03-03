package java_Practice;

class Higher_Education_Institute{
	
	void mtech() {
		
		System.out.println("Congratulations!!..You got Admission for MTech");
	}
}
class Junior_College extends Higher_Education_Institute{
	
	void hsc(){
		System.out.println("Congratulations!!..You got Admission for HSC");	
	}
}
class High_School extends Junior_College{
	void ssc() {
		System.out.println("Congratulations!!..You got Admission for SSC");
	}
}

public class College {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		High_School edu= new High_School();
		edu.mtech();
		edu.hsc();
		edu.ssc();
	}

}
