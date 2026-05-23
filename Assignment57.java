package module1programs;

import java.util.Scanner;

public class Assignment57 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=s.nextInt();
		if ((n<50)&&(n>=0))
		{
			System.out.println("Value of the number is between 10 and 50"); 
		}
		else
		{
			System.out.println("Value of the number is not between 10 and 50"); 	
		}
		s.close();
	}
}