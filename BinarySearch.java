//Binary Search
import java.util.Scanner;
public class BinarySearch{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		int[] numbers = {3, 6, 8, 12, 14, 17, 25, 29, 31, 36, 42, 47, 53, 55, 62};

		System.out.print("Please enter the value you want to search: ");
		int key = keyboard.nextInt();

		int result = binSearch(numbers, key);

		if(result == -1){
			System.out.println("Number not found.");
		}else{
			System.out.println("Number found at numbers["+ result + "]");
		}

	}public static int binSearch(int[] array, int key){
		int lower = 0;
		int higher = array.length-1;

		while(lower<=higher){
			int middle = (lower+higher) / 2;
			if(key == array[middle]){
				return middle;
			}if(key<array[middle]){
				higher = middle -1;
			}else{
				lower = middle+1;
			}
		}
		return -1;
	}
}