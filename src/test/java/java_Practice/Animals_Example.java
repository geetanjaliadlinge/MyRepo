package java_Practice;
class Animal{
	void Jungle() {
		System.out.println("Wild Animals lives in Jungle");
	}
	void Home() {
		System.out.println("Pet Animals lives in Home");
	}
}
class Wild_Animal extends Animal{
	void lion() {
		System.out.println("Lion");
	}
	void tiger() {
		System.out.println("Tiger");
	}
}
class Pet_Animal extends Animal{
	void cat() {
		System.out.println("Cat");
	}
	void dog() {
		System.out.println("Dog");
	}
}
public class Animals_Example {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Wild_Animal w=new Wild_Animal();
		w.Jungle();
		w.lion();
		w.tiger();
		System.out.println("");
		Pet_Animal p=new Pet_Animal();
		p.Home();
		p.cat();
		p.dog();
	}

}
