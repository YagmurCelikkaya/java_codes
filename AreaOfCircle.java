// Write a Java program to print the area and perimeter of a circle.
import java.util.Scanner;
public class AreaOfCircle{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter a radius to evaluate the are and perimeter of a circle");
        double radius = keyboard.nextDouble();
		double perimeter = 2 * radius * Math.PI;
		double area = Math.PI* radius * radius;

		System.out.printf("The area of the circle is %.3f\n" , area);
		System.out.printf("The perimeter of the circle is %.3f\n" , perimeter);


	}
}