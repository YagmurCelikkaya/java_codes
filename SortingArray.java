//Sorting an array
public class SortingArray{
	public static void main(String[] args){
		int[] numbers = {34, 56, 23, 45, 7, 3, 27, 54};
		for(int i = 0; i<numbers.length; i++){
			for(int j =i+1; j<numbers.length; j++){
				int temp;
				if(numbers[i]>numbers[j]){
				temp = numbers[i];
				numbers[i] = numbers[j];
				numbers[j] = temp;
				}
			}
			System.out.print(numbers[i]+",");
		}
	}
}