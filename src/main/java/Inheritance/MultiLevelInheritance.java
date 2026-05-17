package Inheritance;

class Nikhil
{
	void print(String boy)
	{
		System.out.println(boy);
	}
	
}
class Nikita extends Nikhil
{
	void show(String girl) 
	{
		System.out.println(girl);	
	}
	
}
class Rutu extends Nikita 
{
	void dis(String girl)
	{
		System.out.println(girl);
	}
}


public class MultiLevelInheritance {

	public static void main(String[] args) {
		
		
		Nikita nk = new Nikita();
		nk.print("Im Rahul son of Nikhil");
		nk.show("Im Neha Daugter of Nikita");
		Rutu rt = new Rutu();
		rt.print("Im Rahul son of Nikhil");
		rt.show("Im Neha Daughter of Nikita");
		rt.dis("Im Ritika Daughter of Rutu");
	}

}
