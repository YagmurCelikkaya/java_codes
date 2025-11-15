import java.util.Scanner;
public class ModifiedWord {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter your word: ");
        String word = keyboard.nextLine();
        String modifiedWord = "";

        for (int i = 0; i < word.length(); i++) {
            char w = word.charAt(i);
            if (w == 'a'){
                modifiedWord += '6';
            }else if (w == 'e'){
                modifiedWord += '3';
            }else if (w == 'i'){
                modifiedWord += '1';
            }else if (w == 'o'){
                modifiedWord += '0';
            }else {
                modifiedWord += w;
            }
        }System.out.println("Modified word: " + modifiedWord);
    }
}
