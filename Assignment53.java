package module1programs;

import java.util.Scanner;

public class Assignment53 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Principle value : ");
		double p=s.nextDouble();
		System.out.println("Enter the Rate of Interest : ");
		double r=s.nextDouble();
		System.out.println("Enter the Number of years :");
		double n=s.nextDouble();
		double Ans=(p*n*r)/100;
		System.out.println("Simple Interest value is : " +Ans);
		if (Ans>=1000)
		{
			System.out.println("The value is greater than 1000");
		}
		else
		{
			System.out.println("The value is less than 1000");
		}
		s.close();
	}
}