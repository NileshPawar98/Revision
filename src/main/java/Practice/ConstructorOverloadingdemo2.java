package Practice;

class Casio1
{
	int num1;
	int num2;
	String operation;
	
	
	public Casio1()
	{
		this.num1= 0 ;
		this.num2 = 0;
		this.operation = "nothing";
		
	}
	public Casio1(int i)
	{
		this.num1= i;
		this.num2 = 0;
		this.operation = "nothing";
		
	}
	public Casio1(int i, int j, String ap)
	{
		this.num1= i;
		this.num2 = j;
		this.operation = ap;
		
	}
	
}

public class ConstructorOverloadingdemo2 {

	public static void main(String[] args) {

		Casio1 obj = new Casio1(4, 5, "add");
	}

}
