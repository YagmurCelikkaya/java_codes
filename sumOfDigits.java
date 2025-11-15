//Write a Java program and compute the sum of an integer's digits.

import java.util.Scanner;
public class sumOfDigits{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter a value ");
		int value = keyboard.nextInt();
		int total = 0;
		while (value!= 0) {
		    total += value % 10;
		    value/=10;


		}
		System.out.println("The sum of the digits is "+ total + ".");
	}
}
