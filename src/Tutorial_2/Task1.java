package Tutorial_2;

public class Task1 {

	public static void main(String[] args) {
		Employee em=new Employee();
		System.out.println(em.name = "Adarsh");
		System.out.println(em.age = 18);
		System.out.println(em.employeeID=1128);
	}

}
	class Person{
		String name;
		int age;
	}
	
	class Employee extends Person{
		int employeeID;
	}