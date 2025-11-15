//Shortest input
import java.util.Scanner;
import java.util.ArrayList;
public class ShortestWord{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		ArrayList<String> wordList = new ArrayList<>();


		System.out.print("Please enter how many words is your sentence : ");
		int length = keyboard.nextInt();
		keyboard.nextLine();

		for(int i = 0; i<length; i++){
			String word = keyboard.nextLine();
			wordList.add(word);
		}
		String shortest = wordList.get(0);
		for(int i = 1; i<wordList.size(); i++){
			String word = wordList.get(i);
			if(word.length()<shortest.length()){
				shortest = word;
			}
		}
		System.out.println("The shortest word is: " + shortest);
	}
}