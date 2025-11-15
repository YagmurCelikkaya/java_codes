// Write a Java program to compare two numbers.
import java.util.Scanner;
public class CompareNumbers{
	 public static void main(String[] args){
		 Scanner keyboard = new Scanner(System.in);
		 System.out.println("Please enter two values to compare them");
		 System.out.println("1st number: ");
		 int value1 = keyboard.nextInt();
		 System.out.println("2nd number: ");
		 int value2 = keyboard.nextInt();

		 if(value1>value2){
			 System.out.println("The comparison is " + value1 + " > " + value2);
		 }else if ( value1<value2){
			 System.out.println("The comparison is " + value1 + " < " + value2);
		 }else{
			 System.out.println("The comparison is " + value1 + " = " + value2);
		 }
 }
}