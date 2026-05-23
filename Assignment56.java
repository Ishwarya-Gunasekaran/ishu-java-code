package module1programs;

import java.util.Scanner;

public class Assignment56 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the value of i : ");
		int n=s.nextInt();
		for (int i=1;i<=n;i++)
		{
			System.out.println(i); 
		}
		s.close();
	}
}