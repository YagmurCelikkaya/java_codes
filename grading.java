//Grading
import java.util.Scanner;
public class grading {
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter your grade");
		int grade = keyboard.nextInt();
		if(grade <= 100 && grade >=90){
			System.out.println("A");
		}if(grade <90 && grade >=80){
			System.out.println("B");
		}if(grade < 80 && grade >=70){
			System.out.println("C");
		}if(grade < 70 && grade >=60){
			System.out.println("D");
		}if(grade <60 && grade >=50){
			System.out.println("F");
		}else{
			System.out.println("You have failed this class");
		}
	}
}