package module1programs;
import java.util.Scanner;
public class Assignment58 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the marks");
		int n=s.nextInt();
		if (n>=90)
		{
			System.out.println("Grade is A"); 
		}
		else if ((n<90)&&(n>=75))
		{
			System.out.println("Grade is B"); 	
		}
		else if((n<75)&&(n>=50))
		{
			System.out.println("Grade is C");
		}
		else if(n<50)
		{
			System.out.println("Fail");
		}
		s.close();
	}
}