import java.util.*;

public class Arrays{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String Manyas[] = new String[10];

        // Input elements into the array
        for (int i = 0; i < 10; i++) {
            System.out.println("Enter name ");
            Manyas[i] = scanner.nextLine();
        }

        // Display the elements of the array
        System.out.println("The elements in the array are:");
        for (int n = 0; n < 10; n++) {
            System.out.print(Manyas[n]);
        }

        scanner.close();
    }
}