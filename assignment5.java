package module1programs;
public class assignment5 
{
	static void para1(int a)
	{
		System.out.println("Parameterized method 1");
	}
	static void para2(long b)
	{
		System.out.println("Parameterized method 2");
	}
	static void nonpara1()
	{
		System.out.println("Non Parameterized method 1");
	}
	static void nonpara2()
	{
		System.out.println("Non Parameterized method 2");
	}
	public static void main(String[] args) 
	{
		nonpara1();
		para1(60000);
		nonpara2();
		para2(797646748l);
	}
}
