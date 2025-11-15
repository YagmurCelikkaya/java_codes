//Checkerboard
public class Checkerboard{
	public static void main(String[] args){
		String[][] checkerboard = new String[8][8];

		for(int row = 0; row<checkerboard.length; row++){
			for(int col =0; col<checkerboard[row].length; col++){
				if((row+col) % 2 == 1){
					checkerboard[row][col] = "½";
				}else{
					checkerboard[row][col] = "O";
				}
				System.out.print(checkerboard[row][col]+ " ");
			}System.out.println();
		}
	}
}