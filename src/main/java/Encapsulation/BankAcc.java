package Encapsulation;

class Account
{
	private double balance;
	private String username;
	
	public double getBalance() {
		return balance;
	}

	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		if(username != null && !username.isEmpty())
		{
			this.username = username;
		}
		else
		{
			System.out.println("Invalid username");
		}
		
	}
	
	public void depositAmount(double deposite)
	{
		if(deposite>0)
		{
			balance+=deposite;
			System.out.println(deposite+" Rs deposited");
			System.out.println("Current balance: "+balance);
		}
		else
		{
			System.out.println("Invalid deposite amount");
		}
		
	}
	public void withdrawAmount(double withdraw)
	{
		if(withdraw>0 && withdraw <= balance)
		{
			balance-=withdraw;
			System.out.println(withdraw+" Rs Withdrawn");
			System.out.println("Current balance: "+balance);
		}
		else
		{
			System.out.println("Invalid or insufficient Balance");
		}
		
	}
	
	
}

public class BankAcc {

	public static void main(String[] args) {
		
		Account ac= new Account();
		
		ac.setUsername("Rahul Pawar");
		ac.depositAmount(15000);
		ac.withdrawAmount(5000);
		
	}
}
