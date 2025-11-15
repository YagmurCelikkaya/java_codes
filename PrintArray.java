//Printing an array
public class PrintArray{
    public static void main(String[] args){
        int[][] numbers = { {1, 2, 3}, {4, 5, 6} };

        for (int i = 0; i < numbers.length; i++){
            System.out.print("Array " + (i + 1) + " is: ");
            for (int j = 0; j < numbers[i].length; j++){
                System.out.print(numbers[i][j]);
                if (j < numbers[i].length - 1){
                    System.out.print(" ");
                }
            } System.out.println();
        }
    }
}
