package Interface;

interface prinable  // Abstraction using Interface
{
	void print();
}
class Documents implements prinable
{
	public void print()
	{
		System.out.println("Documents printed");
	}
}

class Image implements prinable
{
	public void print()
	{
		System.out.println("Image printed");
	}
}


public class MainApp2 {

}
