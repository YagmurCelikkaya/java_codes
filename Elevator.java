//Elevator
import java.util.Scanner;
import java.util.Random;
public class Elevator{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		Random myRandomNo = new Random();

		// if the call is near to right choose right if they are equal choose the right one again.
		int call;
		do{
			System.out.println("Please enter the floor(0-5): ");
			call = keyboard.nextInt();
		}while(call>5||call<0);
		int right = myRandomNo.nextInt(5);
		int left = myRandomNo.nextInt(5);

		int distanceRight = Math.abs(right-call);
		int distanceLeft = Math.abs(left-call);
		String result;

		if(distanceRight < distanceLeft){
			result = "right";
		}else if(distanceLeft < distanceRight){
			result = "left";
		}else{
			result = "rigth";
		}

		System.out.println("left  right  call  result");
		System.out.printf("%3d  %4d  %4d  %7s%n", left, right, call, result);

	}
}
