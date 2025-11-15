//Taking the th power
import java.util.Scanner;
public class Explonential{
	//Corect the code later
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("This program calculate which values which power you want it to have.");
		System.out.println("Please enter the value: ");
		int value = keyboard.nextInt();
		System.out.println("Please enter the power: ");
		int power = keyboard.nextInt();

		System.out.println(power(power,value));

	}public static int power(int power, int value){
		for(int i = 1; i<=power; i++){
			value*=value;
		}return value;
	}

}