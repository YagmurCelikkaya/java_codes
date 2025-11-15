import java.util.ArrayList;
public class ArrayListPractise{
	public static void main(String[] args){
		ArrayList<String> nameList = new ArrayList<String>();

		System.out.println(nameList);

		nameList.add("Yağmur");
		nameList.add("esra");
		nameList.add("eren");
		nameList.add("kadir");
		nameList.add("osman");
		nameList.add("reyhan");

		System.out.println(nameList);

		nameList.set(4, "melike");
		nameList.add(6, "doğa");
		System.out.println(nameList);

		nameList.remove(2);

		System.out.println(nameList);

		for(int i = 0; i < nameList.size(); i++){
			nameList.set(i, "a");
		}System.out.println(nameList);
	}
}