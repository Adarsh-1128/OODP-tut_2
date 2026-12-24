package Tutorial_2;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog an=new Dog();
		an.walk();
		an.height();   
	}

}

abstract class Animal{
	abstract void walk();
	
	void height() {
		System.out.println("Height");
	}
}

class Dog extends Animal{
	void walk() {
		System.out.println("walks");
	}
}