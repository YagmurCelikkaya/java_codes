//Write a Java program to compute hexagon area.

import java.util.Scanner;
public class AreaOfHex{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter a value to calculate the hexagon area");
		double value = keyboard.nextInt();

		double area =(6*value * value)/(4*Math.tan(Math.PI/6));
		System.out.println("The area of the hexagon is " + area);


	}
}
