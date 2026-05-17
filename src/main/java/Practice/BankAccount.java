package Practice;

public class BankAccount {

	String name;
	int bal;
	
	BankAccount(String name, int bal)
	{
		this.name = name;
		this.bal = bal;
	}
	public void deposite(int amount)
	{
		bal=bal+amount;
		System.out.println(amount+"  deposited successfully: ");
	}
	public void withdraw(int amount)
	{
		if(bal >= amount)
		{
			bal=bal-amount;
			System.out.println(amount+"  Withdrawn successfully");
		}else
		{
			System.out.println("insufficient balance");
		}
	}
	public void display()
	{
		System.out.println("name: "+name);
		System.out.println("Balance: "+bal);
	}
	
	public static void main(String[] args) {
		
		BankAccount BA1 = new BankAccount("Mukesh", 100000);
		BankAccount BA2 = new BankAccount("Rakesh", 100000);
		
		BA1.deposite(10000);
		BA2.deposite(5000);
		
		BA1.withdraw(20000);
		BA2.withdraw(150000);
		
		BA1.display();
		BA2.display();
		
	}
	
}
