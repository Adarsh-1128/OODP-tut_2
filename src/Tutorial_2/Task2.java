package Tutorial_2;

public class Task2 {

	public static void main(String[] args) {
		Child c = new Child();
		c.displayChild();
		c.displayParent();
		c.displayGrant();
	}

}

class GrandParent {
	public void displayGrant() {
		System.out.println("I am Grandparent");
	}
}

class Parent extends GrandParent {
	public void displayParent() {
		System.out.println("I am Parent");
	}
}

class Child extends Parent {
	public void displayChild() {
		System.out.println("I am Child");
	}
}