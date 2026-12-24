package Tutorial_2;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Rectangle r = new Rectangle("Red",10,5);
		r.printArea();
	}

}

class Shape{
	String color;
	
	Shape(String color){
		this.color = color;
	}
	
	void printArea() {
		System.out.println("Area of shape");
	}
}

class Rectangle extends Shape{
	int length;
	int width;
	
	Rectangle(String color,int length, int width){
		super(color);
		this.length = length;
		this.width = width;
	}
	
	@Override
	void printArea() {
		int area = length * width;
		System.out.println("Area of Rectangle: "+area);
	}
}