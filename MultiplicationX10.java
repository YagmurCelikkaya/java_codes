//Write a Java program that takes a number as input and prints its multiplication table up to 10.
import java.util.Scanner;
public class MultiplicationX10{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Please enter a value to evaluate the multiplication table to 10: ");
		int value = keyboard.nextInt();
		int total= 0;
		System.out.print("The numbers are: ");
		for(int i = 0; i<=10; i++){
			total = value * i;
			System.out.print(total + ", ");
		}

	}
}
