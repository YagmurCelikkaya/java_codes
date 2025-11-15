public class ArrayPractise{
	public static void main(String[] args){
		int[] values = {1, 2, 3, 4, 5, 6};
		if(anyNegative(values)){
			System.out.println("The array has negative elements");
		}else{
			System.out.println("The array does not have negative elements");
		}

		moveToRight(values);

	}public static boolean anyNegative(int[] arr){
		for(int col = 0; col < arr.length; col++){
			if(arr[col] < 0){
				return true;
			}
		}return false;
	}public static void moveToRight(int[] arr){
		int temp = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] != arr[arr.length-1]){
				arr[i] = arr[i+1];

			}else{
				arr[0] = arr[arr.length -1];
			}
		}for(int j = 0; j < arr.length; j++){
			System.out.print(arr[j] + " ");
		}
	}
}