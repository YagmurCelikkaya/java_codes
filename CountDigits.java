//Counting digits
import java.util.Scanner;
public class CountDigits{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Please enter a number:");
		int num = keyboard.nextInt();
		int count =0;
		while(num>0){
			num=num/10;//  1234/10=123   123/10=12   12/10=1   1/10=0
			count++;   //       1            2          3        4
		}
		System.out.println("Number of digits:"+count);
	}
}