package module1programs;

import java.util.Scanner;

public class Assignment55 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Year : ");
		int yr=s.nextInt();	
		if((yr%100)==0)
		{
			System.out.println("This year is a Centuary Year");
		}
		else
		{
			System.out.println("This year is a NOT an Centuary Year");
		}
		s.close();
	}	
}