package module1programs;
public class assignment7 
{
	static void add(int a, int b)
	{
		int c=a+b;
		System.out.print("Addition value is:");
		System.out.println(c);
	}
	static void sub(long b,int c)
	{
		long a=b-c;
		System.out.print("Subtraction value is:");
		System.out.println(a);
	}
	static void mul(float f,int a)
	{
		float b=f*a;
		System.out.print("Multiplication value is:");
		System.out.println(b);
	}
	static void div(double a, double b)
	{
		double c=a/b;
		System.out.print("Division value is:");
		System.out.println(c);
	}
	static void mod(int a, int b)
	{
		int c=a%b;
		System.out.print("Modulus value is:");
		System.out.println(c);
	}
	public static void main(String[] args) 
	{
		add(50,70);
		sub(889879854,400);
		mul(7.6f,2);
		div(44.6,2.0);
		mod(40,22);
	}
}