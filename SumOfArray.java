//Calculating the sum of a array
public class SumOfArray{
	public static void main(String[] args){
		double[] values = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		double sum =0.0;
		double average = 0.0;
		for(int i = 0; i<values.length; i++){
			sum +=values[i];
		}
		average = sum/values.length;
		System.out.println("The average of the values array is: " + average);
	}
}