package Constructor;
	
public class ConstructorDemo2 {
	
	int x;
	int y;
	
	ConstructorDemo2()
	{
		System.out.println("Default constructor called");
		 x = 100;
		 y = 200;
	}
	
	ConstructorDemo2(int x, int y)
	{
		System.out.println("Parameterized constructor called");
		this.x=x;
		this.y=y;
		
	}
	
	void display()
	{
		System.out.println(x+y);
	}
	public static void main(String[] args) {
		
		ConstructorDemo2 dm = new ConstructorDemo2();  //
		ConstructorDemo2 dm1 = new ConstructorDemo2(10,20);
		
		dm1.display();
		dm.display();
	}

}
