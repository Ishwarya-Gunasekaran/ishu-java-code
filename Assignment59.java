package module1programs;

import java.util.Scanner;

public class Assignment59 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number A");
		int a=s.nextInt();
		System.out.println("Enter the number B");
		int b=s.nextInt();
		if(a>b)
		{
			System.out.println("Number A is greater than B");
		}
		else if(a<b)
		{
			System.out.println("Number B is greater than A");
		}
		else if(a==b)
		{
			System.out.println("Both the numbers are equal");
		}
		s.close();
	}
}