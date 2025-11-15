//Write a Java program to compute the area of a polygon
//Area of a polygon = (n*s^2)/(4*tan(π/n))
import java.util.Scanner;
public class AreaOfPoly{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter the number of sides of the polygon:");
		double n = keyboard.nextDouble();
		System.out.println("Please enter the length of the sides:");
		double s = keyboard.nextDouble();
		double area;
		area = (n*s*s)/(4*Math.tan(Math.PI/n));
		System.out.printf("The area of the polygon is %.2f \n" , area);


	}
}