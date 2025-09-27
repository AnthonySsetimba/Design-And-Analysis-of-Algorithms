import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

/**
 * A Java program that reads words from a file, stores them in a list,
 * and performs various operations like reversing and removing plurals.
 */
public class WordProcessor {

    public static void main(String[] args) {
        // We use "words.txt" as the default file name.
        // Make sure this file exists in the same directory as your compiled code.
        String filePath = "word.txt";

        ArrayList<String> allWords = new ArrayList<>();

        // 1. Handling FileNotFoundException with a try-with-resources block for safety.
        try (Scanner scanner = new Scanner(new File(filePath))) {
            // The Scanner.next() method reads one word at a time, delimited by whitespace.
            while (scanner.hasNext()) {
                allWords.add(scanner.next());
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: The file '" + filePath + "' was not found.");
            return; // Exit the program if the file is not found.
        }

        // Print the original list of words.
        System.out.println("Original List: " + allWords);

        // 2. Reversing the list.
        // We use the static reverse() method from the java.util.Collections class.
        // It modifies the list in place, so we create a new list for the reversed version.
        ArrayList<String> reversedWords = new ArrayList<>(allWords);
        Collections.reverse(reversedWords);
        System.out.println("Reversed List: " + reversedWords);

        // 3. Removing plurals (words ending with 's').
        // A robust way to remove elements while iterating is to use an Iterator.
        // Using a for loop with a decrementing index is another option but can be confusing.
        Iterator<String> iterator = allWords.iterator();
        while (iterator.hasNext()) {
            String word = iterator.next();
            // Check for plurals and remove if necessary. We also convert to lowercase
            // to ensure case-insensitive matching.
            if (word.toLowerCase().endsWith("s")) {
                iterator.remove();
            }
        }

        // Print the list after removing plurals.
        System.out.println("List after removing plurals: " + allWords);
    }
}
