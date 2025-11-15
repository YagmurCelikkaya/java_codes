import java.util.Scanner;
public class AddNumToArray{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		int[] number = {2, 3, 4, 5, 6};
		System.out.println("You have an array that has 5 integer do you want to add more values in it ? ");
		System.out.print("yes / no");
		String decision = keyboard.nextLine();
		if(decision.equals("yes")){
			System.out.println("How many numbers you want it to add :");
			int index = keyboard.nextInt();
			int[] number = new int[5 + index];
			for(int i = number.length; i<index; i++){
				int newArray[i] = keyboard.nextInt();	//Copy array and create an new one
			}
			for(int i = 0; i<number.length; i++){
				System.out.print("The final array is : { " + number[i] + " }");
			}
		}else{
			Syste.out.println("Exiting program.");
		}

	}
}