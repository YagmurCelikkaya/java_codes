//Decimal to binary
import java.util.Scanner;
public class DecimalToBinary{
	public static void main(String[] args){
		Scanner keyboard = new Scanner(System.in);
		int[] binaries = {128, 64, 32, 16, 8, 4, 2, 1};

		System.out.println("Please enter the number:");
		int num = keyboard.nextInt();
		check(num,binaries);
	}
	public static void check(int num, int[] binaries){
		for(int i = 0; i<binaries.length; i++){
			if(num >= binaries[i]){
				System.out.print("1");
				num -=binaries[i];
			}else{
				System.out.print("0");
			}
		}System.out.println();
	}
}