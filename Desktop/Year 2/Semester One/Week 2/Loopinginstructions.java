import java.util.*;

public class Loopinginstructions {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = scanner.nextInt();
        int w = n;
        for (int i = 1; i <= n; i++) {
            w= w-1;
            System.out.println(w);
        }
        System.out.println("End of For loop.....");
        System.out.println("Start of while loop.....");
        int Q=n;
        while(Q>3){
            System.out.println(Q);
            Q= Q-1;
        }

        scanner.close();
    }    
}
