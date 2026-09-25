import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class WordSearch {
    public static void main(String[] args) throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the file name: ");
        String fileName = input.nextLine();

        System.out.print("Enter the word to search: ");
        String word = input.nextLine();

        int count = 0;

        Scanner file = new Scanner(new File(fileName));

        while (file.hasNext()) {
            String currentWord = file.next();

            if (currentWord.equalsIgnoreCase(word)) {
                count++;
            }
        }

        file.close();

        System.out.println("The word '" + word + "' occurs " + count + " times in the file.");
        input.close();
    }
}