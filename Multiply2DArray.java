public class Multiply2DArray{
	public static void main(String[] args){
		int[][] number = {{4, 6, 8} , {9, 6, 3, 2} , {5, 4, 7, 3}};

		for(int i = 0; i < number.length; i++){
			for(int j = 0; j < number[i].length; j++){
				int current = number[i][j];
				System.out.println("Multiplying " + current + " with all elements");

				for(int row = 0; row < number.length; row++){
					for(int col = 0; col < number[row].length; col++){
						int value = current * number[row][col];
						System.out.println(current + " * " + number[row][col] + " = " + value);
					}
				}System.out.println();
			}
		}
	}
}




