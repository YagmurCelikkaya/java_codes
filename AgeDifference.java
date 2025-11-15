//Finding the age difference using array list
import java.util.ArrayList;
import java.util.Scanner;
public class AgeDifference{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		ArrayList<Integer> ageList = new ArrayList<>();

		System.out.println("How many ages are you going to enter: ");
		int age = keyboard.nextInt();

		System.out.print("Enter the numbers: \n");
		for(int i = 0; i<age; i++){
			int num = keyboard.nextInt();
			ageList.add(num);
		}

		int a = highest(ageList);
		int b = lowest(ageList);
		int ageDifference = a-b;
		System.out.println("The age difference is: " + ageDifference);

	}public static int highest(ArrayList<Integer> ageList){
		int highest = ageList.get(0);
		for(int i = 0; i<ageList.size(); i++){
			if(ageList.get(i)>highest){
				highest = ageList.get(i);
			}
		}
		return highest;
	}public static int lowest(ArrayList<Integer> ageList){
		int lowest = ageList.get(0);
		for(int j = 0; j<ageList.size(); j++){
			if(ageList.get(j)<lowest){
				lowest = ageList.get(j);
			}
		}
		return lowest;
	}

}