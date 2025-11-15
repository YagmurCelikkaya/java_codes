/*
Given two strings comprised of + and -, return a new string which shows how the two strings interact in the following way:
When positives and positives interact, they remain positive.
When negatives and negatives interact, they remain negative.
But when negatives and positives interact, they become neutral, and are shown as the number 0.
*/
import java.util.Scanner;
public class CompString{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter two strings with + , - .");
		System.out.print("First one :  ");
		String str1 = keyboard.nextLine();
		System.out.print("Second one : ");
		String str2 = keyboard.nextLine();

		while(str1.length() != str2.length()){
			System.out.println("They must be has same length.");
			System.out.println("Please enter again.");
			System.out.print("First one :  ");
			str1 = keyboard.nextLine();
			System.out.print("Second one : ");
			str2 = keyboard.nextLine();
		}

		String[] array1 = getArrays(str1);
		String[] array2 = getArrays(str2);

		System.out.print("\t     ");
		for(int i = 0; i<str1.length(); i++){
			if(array1[i].equals(array2[i])){
				if(array1[i].equals("+")){
					System.out.print("+");
				}else if(array1[i].equals("-")){
					System.out.print("-");
				}
			}else{
				System.out.print("0");
			}
		}
		System.out.println();
	}public static String[] getArrays(String str){
		String[] array = new String[str.length()];
		for(int i = 0; i<str.length(); i++){
			array[i] = String.valueOf(str.charAt(i));
		}return array;
	}
}

