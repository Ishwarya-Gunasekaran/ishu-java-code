package module1programs;

public class Assignment38 
{
	static int a=40;
	int b=30;
	
	void update()
	{
		a=50;
		System.out.println("Updated Static Global variable as : "+a);
		b=70;
		System.out.println("Updated Non-static Global variable as : "+b);
	}

	public static void main(String[] args)
	{
		Assignment38 s=new Assignment38();
		System.out.println("Initial Static Global variable is : "+a);
		System.out.println("Initial Non-Static Global variable is : "+s.b);
		s.update();
	}
}