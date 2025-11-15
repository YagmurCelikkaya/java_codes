//Creating an txt file
import java.util.Scanner;
import java.io.*;
public class TxtFile{
	public static void main(String[] args)throws IOException{
			PrintWriter outputFile = new PrintWriter("bbb.txt");
			outputFile.println("selen");
			outputFile.println("yağmur");

			outputFile.close();
			File myFile = new File("bbb.txt");
			Scanner inputFile = new Scanner(myFile);
			String names;

			while(inputFile.hasNext()) {
				names =inputFile.next();
				System.out.println(names);
					}
		inputFile.close();

	}
}