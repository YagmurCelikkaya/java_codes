//Write a Java program to print numbers between 1 and 100 divisible by 3, 5 and both.
public class DivisibleTo3And5{
	public static void main(String[] args){
		int i;
		for(i = 1; i <100; i++){
			if(i%3 ==0){
				System.out.print(i + ",");
			}else if(i%5 == 0){
				System.out.print(i + ",");
			}
		}



	}
}
