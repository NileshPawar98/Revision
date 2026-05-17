package Practice;

public class Mobiles {
	
	String brand;
	int price;
	
	Mobiles(String brand, int price)
	{
		this.brand=brand;
		this.price=price;
		
	}
	
	public void pricelist(Mobiles m)
	{
		if(this.price < m.price )
		{
			System.out.println("Costly");
		}
		else if(this.price > m.price)
		{
			System.out.println("Affordable");
		}
		else
		{
			System.out.println("Equal");
		}
		
	}
	
	public static void main(String[] args) {
		
		Mobiles mb1 = new Mobiles("Apple", 145000);
		Mobiles mb2 = new Mobiles("Samgsung", 175000);
		
		mb1.pricelist(mb2);
	}
	

}
