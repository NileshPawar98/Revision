package Polymorphism;

public class Demo1 {   //method overloading  // Complie time polymorphism

	
	public void demo()
	{
		System.out.println(" this is demo method");
	}
	public void demo(int a )
	{
		System.out.println(a);
	}
	public void demo(int a, int b)
	{
	
		System.out.println(a+b);
	}
		
	
	public static void main(String[] args) {
		
		Demo1 d = new Demo1();
		
		d.demo();
		d.demo(100);
		d.demo(120, 130);
	}

}
