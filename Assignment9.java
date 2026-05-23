package module1programs;

import java.util.Scanner;

public class Assignment9
{
	static Scanner s1=new Scanner(System.in);
	
static void circumofcircle()
	{
		System.out.println("Please enter the value of r");
		double r=s1.nextDouble();
		double circumcircle=Math.PI*r*r;
		System.out.println("The Cirumference of Circle is : "+circumcircle);		
	}

static void areaofcircle()
	{
		System.out.println("Please enter the value of r");
		double r=s1.nextDouble();
		double areacir=2*Math.PI*r;
		System.out.println("The Area of Circle is : "+areacir);
	}

static void areaoftri()
	{
		System.out.println("Please enter the value of b");
		double b=s1.nextDouble();
		System.out.println("Please enter the value of h");
		double h=s1.nextDouble();
		double areatri=0.5*b*h;
		System.out.println("The Area of Triangle is : "+areatri);
	}

static void circumoftri()
	{
		System.out.println("Please enter the value of a");
		int a=s1.nextInt();
		System.out.println("Please enter the value of b");
		int b=s1.nextInt();
		System.out.println("Please enter the value of c");
		int c=s1.nextInt();
		int cirtri=a+b+c;
		System.out.println("The Cirumference of Triangle is : "+cirtri);
	}

static void areaofsqu()
	{
	System.out.println("Please enter the value of a");
	int a=s1.nextInt();
	int areasqu=4*a;
	System.out.println("The Area of Square is : "+areasqu);
	}

static void circumofsqu()
	{
		System.out.println("Please enter the value of a");
		int a=s1.nextInt();
		int cirsqu=a*a;
		System.out.println("The Cirumference of Square is : "+cirsqu);
	}

static void areaofrect()
	{
		System.out.println("Please enter the value of a");
		int a=s1.nextInt();
		System.out.println("Please enter the value of b");
		int b=s1.nextInt();
		int arearec=a*b;
		System.out.println("The Area of Rectangle is : "+arearec);
	}
	
static void circumofrect()
	{
		System.out.println("Please enter the value of a");
		int a=s1.nextInt();
		System.out.println("Please enter the value of b");
		int b=s1.nextInt();
		int cirrec=2*(a+b);
		System.out.println("The Circumference of Rectangle is : "+cirrec);
	}

public static void main(String[] args)
	{
		areaofcircle();
		circumofcircle();
		areaoftri();
		circumoftri();
		areaofsqu();
		circumofsqu();
		areaofrect();
		circumofrect();
		s1.close();	
	}
}