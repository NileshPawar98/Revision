package Abstraction;

/*
 * 
 * 1️⃣ Shape System 🔺 (Best Starter)
Method: calculateArea()
Classes:
	Circle
	Rectangle
	Triangle

👉 Focus:
	Abstract method
	Different implementations
 */






abstract class Shape
{
	abstract void calculateArea();
	void display()
	{
		System.out.println("Calculating Shape Area.....");
	}
}

class Circle extends Shape
{
	double radius = 5;
	void calculateArea()
	{
		double area = 3.14 * radius * radius;
		System.out.println("Circle area: "+area);
	}
}
class Rectangle extends Shape
{
	double lenght = 4; double width = 3;
		
	void calculateArea()
	{
		double result = lenght * width;
		System.out.println("Rectangle area: " + result);
	}
}
class Triangle extends Shape
{
	double base = 4;
	double height = 2;
	void calculateArea()
	{
		double result = (base*height)/2;
		System.out.println("Triangle area: "+result);
	}
	
}

public class ShapeSystem {

	
	public static void main(String[] args) {
		
		Shape s = new Circle();
		s.display();
		s.calculateArea();
		
		Shape s1 = new Rectangle();
		s1.calculateArea();
		
		Shape s2 = new Triangle();
		s2.calculateArea();
	}
}
