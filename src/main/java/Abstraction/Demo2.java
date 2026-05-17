package Abstraction;

abstract class Vahicals
{
	int no_of_tyres;
	void displayTyres()
	{
		System.out.println("No of tyres: "+ no_of_tyres);
	}
	
	abstract void start();
	
	}

class Car1 extends Vahicals
{

	void start()
	{
		no_of_tyres = 4;
		System.out.println("Car Starts with Key");
	}
}

class Scooter1 extends Vahicals
{
	void start()
	{
		no_of_tyres = 2;
		System.out.println("Scooter Starts with kick");
	}
	
	
}
public class Demo2 {
	
	public static void main(String[] args) {
		
		Vahicals ca = new Car1();   // Polymorphism not used
		ca.start();
		ca.displayTyres();
		
		
		System.out.println();
		
		Vahicals sc = new Scooter1();  // Polymorphism not used
		sc.start();
		sc.displayTyres();
		
		
		
	}
	

}
