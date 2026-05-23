package module1programs;

import java.util.Scanner;

public class Assignment10 
{

	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter the value of a");
		int a=s1.nextInt();
		System.out.println("Please enter the value of b");
		int b=s1.nextInt();
		System.out.println("Please enter the value of c");
		int c=s1.nextInt();
		int average=(a+b+c)/3;
		System.out.println("The Average of three numbers is : "+average);
		s1.close();
	}
}