package Abstraction;

interface Payment      // Abstraction using interface
{
	 void pay();
}

class UPIpayments implements Payment
{
	public void pay()
	{
		System.out.println("Paid using UPI");
	}
}
class NetBanking implements Payment
{
	public void pay()
	{
		System.out.println("Paid using NetBanking");
	}
		
}
class CheckOut
{
	void paymentProcessing(Payment payment)
	{
		payment.pay();
	}
}

public class AbstractionusingInterface {
	
	public static void main(String[] args) {
		
		//1
		
		
		
	}

}
