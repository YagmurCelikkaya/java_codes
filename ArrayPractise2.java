import java.util.Random;
import java.util.Scanner;
public class ArrayPractise2{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter -rock-paper-scissors-");
		System.out.print("Your choice is : ");
		String humanChoice = keyboard.nextLine();

		while( !(humanChoice.equals("rock") || humanChoice.equals("paper") || humanChoice.equals("scissors") ) ){
			System.out.println("Invalid input");
			humanChoice = keyboard.nextLine();
		}
		String compChoice = determineCompChoice();
		System.out.print("Computers choice is : " + compChoice + "\n");

		determineWinner(humanChoice,compChoice);

	}public static String determineCompChoice(){
		Random random = new Random();
		String[] game = {"rock", "paper", "scissors"};
		int choice = random.nextInt(game.length);
		return game[choice];
	}public static void determineWinner(String humanChoice , String compChoice){
		 if(humanChoice.equals(compChoice)) {
			System.out.println("It's a tie!");
		}else if((humanChoice.equals("rock") && compChoice.equals("scissors") ) ||
		    (humanChoice.equals("paper") && compChoice.equals("rock")) ||
		    (humanChoice.equals("scissors") && compChoice.equals("paper") ) ) {
		     System.out.println("You win!");
		}else{
		     System.out.println("Computer wins!");
		}
	}
}