package Inheritance;

class Parent
{
	void show(String name)
	{
		System.out.println("Parent Name: "+name);
	}
}
class Child1 extends Parent
{
	void Displaychild1(String name)
	{
		System.out.println("Child1 name: "+name);
	}
}
class Child2 extends Parent
{
	void Displaychild2(String name)
	{
		System.out.println("Child2 name: "+name);
	}
}

public class HierarchicalInheritance {

	
	public static void main(String[] args) {
		
		Child1 ch1 = new Child1();
		
		ch1.show("Vishnu");
		ch1.Displaychild1("Arjun");
		
		
		Child2 ch2 = new Child2();
		
		ch2.show("Vishnu");
		ch2.Displaychild2("Sanjay");
		
	}
	
	
	
}
