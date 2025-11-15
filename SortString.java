//Sorting an string array
public class SortString{
	public static void main(String[] args){
		String[][] words = { {"b", "a", "t", "h" },{"t", "e", "n", "s"},
		{"j", "a", "c", "k"},{"l", "a", "z", "y"}};

		String[] result = new String[words.length];

		for(int i = 0; i<words.length; i++){
			String word = "";
			for(int j = 0; j<words[i].length; j++){
				word += words[i][j];
			}result[i] = word;
		}
		for(int i =0; i<result.length; i++){
			System.out.println(result[i]);
		}
	}
}