package Polymorphism;

//All method name should be same
//All method should be in same class
//All method parameter should be different


public class MothdOverloading {
	
	public void car()
	{
		System.out.println("car");
	}
	public void car(int x)
	{
		System.out.println(x);
	}
	public void car(int price, String model)
	{
		System.out.println(price);
		System.out.println(model);
		
	}
	public void car(String model, int price)
	{
		System.out.println(model);
		System.out.println(price);
	}
	
	public static void main(String[] args) {
		
		
		MothdOverloading mo = new MothdOverloading();
		mo.car();
		mo.car(10000);
		mo.car(10000, "Kia");
		mo.car("Toyota", 10000);
		
		
	}
}
