package module1programs;

import java.util.Scanner;

public class Assignment60 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the units");
		int unit=s.nextInt();
		if(unit<=100)
		{
			System.out.println("Your Electricity bill is ₹5/unit");
		}
		else if(unit>100)
		{
			System.out.println("Your Electricity bill is ₹10/unit");
		}
		s.close();
	}
}