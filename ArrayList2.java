//Creating an array list
import java.util.ArrayList;
import java.util.Scanner;
public class ArrayList2{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		ArrayList<Integer> numbersList = new ArrayList<>();

		System.out.println("Enter the how many elements you want to add: ");
		int numElements = keyboard.nextInt();

		System.out.print("Enter the numbers: \n");
		for(int i = 0; i<numElements; i++){
			int num = keyboard.nextInt();
			if (numbersList.contains(num)) {
				System.out.println("You've just entered the same number.");
				continue;
            }
			numbersList.add(num);
		}
		System.out.println("The numbers you entered : " + numbersList);
	}
}
