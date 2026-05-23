package Encapsulation;

public class Encapsulation2 {

	
	private String bike;
	private int price;
	
	public String getBike() {
		return bike;
	}
	public void setBike(String bike) {
		this.bike = bike;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public static void main(String[] args) {
		
		
		Encapsulation2 EP = new Encapsulation2();
		EP.setBike("Bajaj");
		EP.setPrice(5000);
		System.out.println("Bike: "+EP.getBike());
		System.out.println("Bike Price: "+EP.getPrice());
		
	}
	
	
	
	
	
	
}
