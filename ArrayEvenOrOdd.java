//Create an array list and get the even and odd numbers
import java.util.Scanner;
import java.util.ArrayList;
public class ArrayEvenOrOdd{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		ArrayList<Integer> numbersList = new ArrayList<>();
		ArrayList<Integer> evenList = new ArrayList<>();
		ArrayList<Integer> oddList = new ArrayList<>();

		System.out.println("Please enter how many numbers you want to enter: ");
		int length = keyboard.nextInt();

		System.out.print("Please enter the numbers: \n");
		for(int i =0; i<length; i++){
			int enteredNum = keyboard.nextInt();
			if(numbersList.contains(enteredNum)){
				System.out.println("Same number entered.");
				i--;
				continue;
			}
			numbersList.add(enteredNum);
		}

		check(numbersList,evenList,oddList);
		System.out.println();
		System.out.println(numbersList + " => even numbers " +evenList);
		System.out.println(numbersList + " => odd numbers  " +oddList);


	}public static void check(ArrayList<Integer> arrayList, ArrayList<Integer> evenList, ArrayList<Integer> oddList){
		for(int i =0; i<arrayList.size(); i++){
			if(arrayList.get(i)%2 == 0){
				evenList.add(arrayList.get(i));
			}else {
				oddList.add(arrayList.get(i));
			}
		}
	}
}