package module1programs;
import java.util.Scanner;
public class Assignment52
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		char a = s.next().charAt(0);
		{
		
			if ((a =='a')||(a=='e')||(a=='i')||(a=='o')||(a=='u'))
			{
				System.out.println("It is a VOWEL");
			}	
			else
			{
				System.out.println("It is a Consonent");
			}
			s.close();
		}
	}
}