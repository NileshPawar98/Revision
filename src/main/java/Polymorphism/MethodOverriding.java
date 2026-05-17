package Polymorphism;

class A
{
	public void car(String model, int price) 
	{
		System.out.println("A_Class"+ model+": "+price);
	}
	
}
class B extends A
{
	@Override
	public void car(String model, int price) 
	{
		System.out.println("B_Class"+ model+": "+price);
	
	}
		
}

public class MethodOverriding {

	public static void main(String[] args) {
		
		A a1= new A();
		a1.car(" Mahendra", 25000);
		A a = new B();
		a.car(" Kia", 20000);
		
	}
	
}
