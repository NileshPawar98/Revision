package Abstraction;

abstract class HDFC {
	int chequeAmt;

	// Common method 
	void payment() {
		paid();   //Calling abstract method
		System.out.println("Cheque processed by HDFC: " + chequeAmt);
	}

	//abstract method
	abstract void paid();
}

class Axis extends HDFC {
	void paid() {
		chequeAmt = 10000;
		System.out.println("Axis Bank processing cheque...");
	}

}

class ICICI extends HDFC {
	void paid() {
		chequeAmt = 15000;
		System.out.println("ICICI Bank processing cheque...");
	}

}

public class Banks {

	public static void main(String[] args) {
		
		HDFC hd = new Axis();
		hd.payment();
		
		System.out.println("-------------------");
		
		HDFC ic = new ICICI();
		ic.payment();

	}
}
