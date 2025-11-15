//Creating all the possible 2-digit numbers using the given array
public class Possible2DigitNumbers{
	public static void main(String[] args){
		int[] numbers = {0, 1, 2, 3, 4};
		combination(numbers);
	}
	public static void combination(int[] numbers){
		for(int i = 0; i<numbers.length; i++){
			if(numbers[i]==0){
				continue;
			}
			System.out.println();
			for(int j =0; j<numbers.length; j++){
				int num = (numbers[i]*10)+numbers[j];
				System.out.print(" " +num);
			}
		}System.out.println("\n");
	}
}