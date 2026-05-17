package Practice;

public class Books {
	
	String title;
	int price;
	
	
	Books(String title, int price)
	{
		this.title=title;
		this.price=price;
	}
	
	public void dis()
	{
		System.out.println(title+"  "+price);
	}
	public static void main(String[] args) {
		
		
		Books b1 = new Books("gita", 250);
		Books b2 = new Books("Kuran", 250);
		
		b1.dis();
		b2.dis();
				
		
	}
	

}
