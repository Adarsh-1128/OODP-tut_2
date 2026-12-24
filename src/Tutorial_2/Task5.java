package Tutorial_2;

public class Task5 {
    public static void main(String[] args) {

        Dog5 dog = new Dog5("Buddy", 20.5, "Brown", 4,
                "Labrador", true);

        Cat5 cat = new Cat5("Kitty", 4.2, "White", 2,
                30.5);

        dog.display();
        cat.display();
    }
}

class Animal5 {
    String name;
    double weight;
    String color;
    int age;

    Animal5(String name, double weight, String color, int age) {
        this.name = name;
        this.weight = weight;
        this.color = color;
        this.age = age;
    }
}

class Dog5 extends Animal5 {
    String breed;
    boolean isIndoor;

    Dog5(String name, double weight, String color, int age,
         String breed, boolean isIndoor) {
        super(name, weight, color, age);
        this.breed = breed;
        this.isIndoor = isIndoor;
    }

    void display() {
        System.out.println("Dog Details:");
        System.out.println("Name: " + name);
        System.out.println("Weight: " + weight);
        System.out.println("Color: " + color);
        System.out.println("Age: " + age);
        System.out.println("Breed: " + breed);
        System.out.println("Indoor: " + isIndoor);
    }
}

class Cat5 extends Animal5 {
    double height;

    Cat5(String name, double weight, String color, int age,
         double height) {
        super(name, weight, color, age);
        this.height = height;
    }

    void display() {
        System.out.println("\nCat Details:");
        System.out.println("Name: " + name);
        System.out.println("Weight: " + weight);
        System.out.println("Color: " + color);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
    }
}