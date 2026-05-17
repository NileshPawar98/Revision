package Constructor;

public class ConstructorDemo {

	String book;
	int price;
	
	
	ConstructorDemo(String x, int y)
	{
		this.book=x;
		this.price=y;
	}
	
	void show()
	{
		System.out.println(book+": "+price);
	}
	
	public static void main(String[] args) {
		
		ConstructorDemo cd = new ConstructorDemo("Think Big", 150);
		
		cd.show();
	}
	
	
}
