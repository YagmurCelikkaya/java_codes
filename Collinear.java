import java.util.Scanner;
public class Collinear{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter the first cordinates.");
		System.out.print("x : ");
		int firstX = keyboard.nextInt();
		System.out.print("y : ");
		int firstY = keyboard.nextInt();
		System.out.println();
		System.out.println("Please enter the second cordinates.");
		System.out.print("x : ");
		int secondX = keyboard.nextInt();
		System.out.print("y : ");
		int secondY = keyboard.nextInt();
		System.out.println("The cordinates are ("+firstX+","+firstY+"),("+secondX+","+secondY+")");
		boolean collinearity= checkCollinearity(firstX,firstY,+secondX,secondY);
		if(collinearity){
			System.out.println("They are collinear vectors.");
		}else{
			System.out.println("They are non-collinear vectors.");
		}

	}public static boolean checkCollinearity(int x , int y, int a, int b){
		return (x*b == y*a);
	}
}