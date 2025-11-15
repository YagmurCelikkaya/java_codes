//Finding the duplicated number
public class FindeDuplicated{
	public static void main(String[] args){
		int[] values = {2, 4, 76, 43, 3, 56, 7, 5, 354,};

		int duplicate_count = 0;
		for(int i = 0; i<values.length; i++){
			for(int j = i+1; j<values.length; j++){
				if(values[i] == values[j]){
					System.out.println("Duplicated number is " + values[i]);
					duplicate_count += 1;
					if(duplicate_count == 0){
						System.out.println("Thre is not any duplicate");
					}
				}
			}
		}
	}
}