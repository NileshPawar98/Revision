package Abstraction;

/*
 * 2️⃣ Bank Interest System 🏦
Method: getInterestRate()

Classes:
	SBI
	HDFC
	ICICI

👉 Focus:
	Different return values
	Real-world logic
 */




abstract class InterestRate

{
	double interestRate;

	void rateList() {
		System.out.println("Getting interest rates from Banks..");
	}

	abstract void display();

}

class SBI extends InterestRate
{
	@Override
	void display() 
	{
		interestRate = 7.5;
		System.out.println("SBI Interest rate is : "+interestRate);		
	}
	
}

class HDB extends InterestRate 
{
	@Override
	void display()
	{
		interestRate = 8.5;
		System.out.println("HDB Interest rate is : "+interestRate);	
	}
}

class IDFC extends InterestRate 
{
	@Override
	void display()
	{
		interestRate = 9.5;
		System.out.println("IDFC Interest rate is : "+interestRate);	
	}

}

public class BankInterestSystem {

	public static void main(String[] args) {
		
		InterestRate in1 = new SBI();
		in1.rateList();
		in1.display();
		
		InterestRate in2 = new HDB();
		in2.display();
		
		InterestRate in3 = new IDFC();
		in3.display();
		
	}
	
	
}
