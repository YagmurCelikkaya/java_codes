public class CommonElements{
	public static void main(String[] args){
		int[] arr1 = {1, 5, 10, 20, 40, 80};
		int[] arr2 = {6, 7, 20, 80, 100};
		int[] arr3 = {3, 4, 15, 20, 30, 70, 80, 120};

		System.out.print("The numbers that common in three arrays : " );
		for(int i = 0; i < arr3.length; i++){
			for(int j = 0; j < arr2.length; j++){
				for(int k = 0; k < arr1.length; k++){
					if(arr1[k] == arr2[j] && arr2[j] == arr3[i]){
						System.out.print(arr3[i] + ", ");
					}
				}
			}
		}System.out.println();


	}
}