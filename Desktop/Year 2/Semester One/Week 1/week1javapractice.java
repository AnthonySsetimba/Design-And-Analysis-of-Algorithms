import java.util.scanner;

public class week1javapractice {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String Name = scanner.nextLine();

        System.out.println("Hello, " + Name + "!");
    }
}