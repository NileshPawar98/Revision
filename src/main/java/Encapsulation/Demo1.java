package Encapsulation;

class Human
{
	private int age;
	private String name;

	
	public int getAge()
	{
		return age;
	}
	public void setAge(int age)
	{
		if(age>0)
		{
			this.age=age;
		}
		else
		{
			System.out.println("Invalid age");
		}
		
	}
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		if(name != null && !name.isEmpty())
		{
			this.name=name;
		}
		else
		{
			System.out.println("Invalid Name");
		}
		
	}

}
	

public class Demo1 {

	public static void main(String[] args) {
		
		Human hm = new Human();
		hm.setAge(30);
		hm.setName("Rahul");
		
		
		System.out.println(hm.getAge()+":"+hm.getName());
		
		
		
		
	}
}
