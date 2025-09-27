import java.io.FileNotFoundException; // Import exception for file not found
import java.util.*;                   // Import all utility classes (like Scanner, ArrayList)
import java.io.File;                  // Import File class for file handling
import java.util.ArrayList;           // Import ArrayList class
import java.util.Iterator;            // Import Iterator class (not used in this code)

public class myJavaColections {       // Define a public class named myJavaColections
    public static void main(String[] args) throws FileNotFoundException{ // Main method, program entry point

        ArrayList<String> allwords = new ArrayList<String>(); // Create an ArrayList to store words

        // The following line tries to create a Scanner to read from "word.txt"
        // This can throw FileNotFoundException, so it must be handled
        Scanner scanner =new Scanner(new File("word.txt"));

        // While there are more words in the file
        while (scanner.hasNext()) {
            String word = scanner.next(); // Read the next word
            allwords.add(word);           // Add the word to the ArrayList
        }
        System.out.println(allwords);     // Print all words read from the file

        // remove all plurals usinf for loop
        for (int i = 0; i < allwords.size(); i++) { // Loop through the ArrayList
            String word = allwords.get(i); // Get the word at index i
            if (word.endsWith("s")) {      // Check if the word ends with 's'
                allwords.remove(i);        // Remove the word if it is plural
                i--;                       // Decrement i to account for the removed element
            }
        }

        
        scanner.close();                  // Close the scanner to free resources
    }
    
}
