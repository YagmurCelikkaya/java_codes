//Print the who liked your post.
import java.util.Scanner;
import java.util.ArrayList;
public class LikedPost{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		ArrayList<String> nameList = new ArrayList<>();

		System.out.print("Enter how many friends do you have: ");
		int nameLength = keyboard.nextInt();
		keyboard.nextLine();

		System.out.println("Please enter your friends names");
		for(int i = 0; i<nameLength; i++){
			String names = keyboard.nextLine();
			if(nameList.contains(names)){
				System.out.println("You entered the same name");
				i--;
				continue;
			}
			nameList.add(names);
		}

		System.out.println("Enter how many people liked your insta post ;)");
		int like = keyboard.nextInt();
		if(like == 0){
			System.out.println("[no one liked this]");
		}else if(like == 1){
			System.out.println("[" + nameList.get(0)+" likes this]");
		}else if(like == 2){
			System.out.println("["+nameList.get(1)+ " and " +nameList.get(0)+ " like this]");
		}else if(like == 3){
			System.out.println("["+nameList.get(2)+","+nameList.get(0)+" and "+nameList.get(1)+" liked this]");
		}else if(like >=4){
			System.out.println("["+nameList.get(0)+", "+nameList.get(2)+" and "+(like-2)+ " other liked]");
		}
	}
}












