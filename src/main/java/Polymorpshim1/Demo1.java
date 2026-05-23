package Polymorpshim1;

class A
{
	public void m1()   //Method Overriding - Run time polymorphism
	{
		System.out.println("M1 method from class A");
	}
}

class B extends A
{
	
	public void m1()
	{
		System.out.println("M1 method from class B");
	}
}


public class Demo1 {

	public static void main(String[] args) {
		
		/*
		 * A a = new A(); 
		 * a.m1();
		 * 
		 * B b = new B();
		 *  b.m1();
		 *  b.m2();
		 */
	
	//	B b = new B();
	
		A a = new B();
		a.m1();   //M1 method from class A
		        	//M1 method from class B
		
		
		
	}
	
	
}
