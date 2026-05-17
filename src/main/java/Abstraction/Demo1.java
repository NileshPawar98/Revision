package Abstraction;

abstract class Vehical   // Abstract class 
{
	int no_of_tyres;
	void displaytyres()
	{
		System.out.println("No of tyres: "+no_of_tyres);
	}
	
	abstract void starts();
}

class Car extends Vehical
{
	void starts()
	{
		no_of_tyres=4;
		System.out.println("Car starts with key");
	}
	
}
class Bike extends Vehical
{
	void starts()
	{
		no_of_tyres = 2;
		System.out.println("Bike starts with kick");
	}
}


public class Demo1 {

	public static void main(String[] args) {

		Vehical car = new Car();
		car.starts();
		car.displaytyres();
		
		System.out.println();
		
		Vehical bike = new Bike();
		bike.starts();
		bike.displaytyres();
		
		
	}

}
