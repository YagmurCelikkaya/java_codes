//Swaping number
import java.util.Scanner;
public class SwapNumbers{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = keyboard.nextInt();

		int rev=0;
		while(num!=0){
			rev=rev*10 + num%10;  // 0+1234%10=4    40+3=43     430+2=432   4320+1=4321
			num=num/10;           // 1234/10=123    123/10=12   12/10=1     1/10=0
		}
		System.out.println("The number you entered after swapping: " +rev);
	}
}