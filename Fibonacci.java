//fibonacci series
import java.util.Scanner;
public class Fibonacci{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Please enter a number for until which fibonacci number you want it to be printed: ");
		int num = keyboard.nextInt();
		for(int i =1; i<=num; i++){
			if(num==1){
				System.out.println("1st number : " +fib(i));
			}else if(num==2){
				System.out.println("2nd number : " + fib(i));
			}else if(num==3){
				System.out.println("3rd number : " + fib(i));
			}else{
		     	System.out.println(i+ "th number : " + fib(i));
			}
		}
	}public static int fib(int x){
		if(x==1 || x ==2){
			return 1;
		}
		return fib(x-2)+fib(x-1);
	}
}