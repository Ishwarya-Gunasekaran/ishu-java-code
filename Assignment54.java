package module1programs;

import java.util.Scanner;

public class Assignment54 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Age : ");
		int age=s.nextInt();
		if(age >=60)
		{
			System.out.println("Congrats!! You are eligible for a Senior Citizen discount");
		}
		else
		{
			System.out.println("Sorry!! You are NOT eligible for a Senior Citizen discount");
		}
		s.close();
	}	
}