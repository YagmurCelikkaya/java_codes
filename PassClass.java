//Deciding passing the class depending to projects and grade
import java.util.Scanner;
public class PassClass{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Please enter your grade and the projects that you completed.");
		int grade, projects;
		do{
			System.out.print("Grade: ");
			grade = keyboard.nextInt();
			if(grade >100 ||grade<0){
				System.out.println("Invalid input.If you for real I hope you didn't pass.");
			}
		}while(grade >100 || grade<0);

		do{
			System.out.print("Projects: ");
			projects = keyboard.nextInt();
			if(projects >15 || projects<0){
				System.out.println("Invalid input.You didn't even know how much projects you've done.");
			}
		}while(projects >15 || projects<0);
		finalGrade(grade,projects);

	}
	public static void finalGrade(int grade, int projects){
		if(grade>90 || projects >10){
			System.out.println("Congratulations:) your final grade is  100!!");
		}else if(grade>75 && projects >5){
			System.out.println("Good work.Your final grade is 90.");
		}else if(grade>50 && projects >2){
			System.out.println("Good.Work better next year.");
		}else{
			System.out.println("You will pass easily this course if you are not an idiot.But you are, so see you next year:)");
		}
	}
}