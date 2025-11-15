import java.util.Scanner;
public class MathClasses{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);

		System.out.print("Number of weeks taking Mathematic class : ");
		int week = keyboard.nextInt();
		double[] hours = new double[week];

		for(int i = 0; i<week; i++){
			System.out.print("Week "+(i+1)+" hours: ");
			hours[i] = keyboard.nextDouble();
		}
		System.out.print("Enter T for total hours, A for average hours per week: ");
		keyboard.nextLine();
		String input = keyboard.nextLine().toUpperCase();

		double sum =0.0;

		if(input.equals("T")){
			for(int i =0; i<hours.length; i++){
			sum+=hours[i];
			}
			System.out.println(sum+" hours");
		}else if(input.equals("A")){
			for(int i =0; i<hours.length; i++){
				sum+=hours[i];
			}
			double average = sum/week;
			System.out.printf("%.2f hours\n",average);
		}else{
			System.out.println("Invalid output");
		}
	}
}