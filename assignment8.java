package module1programs;

public class assignment8 
{
	public static void main(String[] args)
	{
	double areaofcircle,circumofcircle,areaoftri,circumoftri,areaofsqu,circumofsqu,areaofrect,circumofrect;
	double r=2.0,a=2.2,b=3.6,c=4.3,h=1.0;
	areaofcircle=2*Math.PI*r; //Area of Circle
	System.out.print("Area of circle:");
	System.out.println(areaofcircle);
	circumofcircle=Math.PI*r*r; //Circumference of Circle
	System.out.print("Circumference of circle:");
	System.out.println(circumofcircle);
	areaoftri=0.5*b*h; //Area of Triangle
	System.out.print("Area of Triangle:");
	System.out.println(areaoftri);
	circumoftri=a+b+c; //Circumference of Triangle
	System.out.print("Circumference of Triangle:");
	System.out.println(circumoftri);
	areaofsqu=4*a; //Area of Square
	System.out.print("Area of Square:");
	System.out.println(areaofsqu);
	circumofsqu=a*a; //Circumference of Square
	System.out.print("Circumference of Square:");
	System.out.println(circumofsqu);
	areaofrect=a*b; //Area of Rectangle
	System.out.print("Area of Rectangle:");
	System.out.println(areaofrect);
	circumofrect=2*(a+b);//Circumference of Rectangle
	System.out.print("Circumference of Rectangle:");
	System.out.println(circumofrect);
	}
}
