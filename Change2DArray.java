public class Change2DArray{
	public static void main(String[] args){
		int[][] numbers = {{3, 4, 5} , {6, 7, 8 ,9} ,{9, 10,11}};

		System.out.println("original array: ");
		for(int row = 0; row < numbers.length; row++){
			for(int col = 0; col < numbers[row].length; col++){
				System.out.print(numbers[row][col] + " ");
			}System.out.println();
		}
		changeArray(numbers);

	}public static void changeArray(int[][] array){
		System.out.println("Changed Array : ");
		for(int i = array.length - 1 ; i >= 0; i--){
			for(int j = 0; j < array[i].length; j++){
				System.out.print(array[i][j] + " ");
			}System.out.println();
		}

	}

}
