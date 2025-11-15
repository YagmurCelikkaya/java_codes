//Binary to decimal
import java.util.Scanner;
public class BinaryToDecimal{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter a binary number: ");
		int binary = keyboard.nextInt();
		int decimal = 0;
		int power = 1;

		while(binary>0){
			int lastDigit = binary%10;
			decimal += lastDigit * power;
			binary /=10;
			power *=2;
		}
		System.out.println(decimal);
	}
}