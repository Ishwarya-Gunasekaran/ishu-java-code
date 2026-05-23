package module1programs;

public class Assignment37 
{

	static int a=90; //Global static variable
	int b=140; // Global instance variable
	static Assignment37 a1=new Assignment37();
	static void add()
	{
	int add=a+(a1.b);
	System.out.println("Addition value is : "+add);
	}
	void sub()
	{
	int sub=b-a;
	System.out.println("Subtraction value is : "+sub);
	}
	public static void main(String[] args)
	{
	add();
	a1.sub();
	}
}