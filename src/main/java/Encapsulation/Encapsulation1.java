package Encapsulation;

public class Encapsulation1 {
	
	private String car;
	private int price;
	
	
	public String getCar() {
		return car;
	}
	public void setCar(String car) {
		this.car = car;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		if(price >= 0)
		{
			this.price = price;
		}
		else
		{
			System.out.println("invalid price");
		}
		
	}
	
	public static void main(String[] args) {
		
		Encapsulation1 ep = new Encapsulation1();
		ep.setCar("XUV700");
		ep.setPrice(10000);
		
		System.out.println("Car: "+ep.getCar());
		System.out.println("Price: "+ep.getPrice());

	}
	
}
