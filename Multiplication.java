//Multiplication table
import java.util.Scanner;
public class Multiplication{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Please enter a number for multiplication table: ");
		int num = keyboard.nextInt();
		System.out.print("    ");
		for(int i=1; i<=num; i++){
			System.out.printf("%4d",i);//Add spaces after each number
		}System.out.println();
		System.out.print("    ");
		for(int i=1; i<=num; i++){
			System.out.print("----");
		}System.out.println();
		for(int i=1; i<=num; i++){
			System.out.printf("%2d |" , i);
			for(int j=1; j<=num; j++){
				System.out.printf("%4d" , i*j);
			}System.out.println();
		}
	}
}