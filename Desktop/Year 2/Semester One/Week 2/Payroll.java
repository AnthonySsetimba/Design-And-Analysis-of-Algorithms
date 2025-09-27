import java.util.*;

public class Payroll {



    
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        System.out.println("Enter your name: ");
        String C_Name=scanner.nextLine();
        System.out.println("Enter TIN: ");
        double TIN=scanner.nextDouble();
        System.out.println("Enter Amount: ");
        double Amount=scanner.nextDouble();
        
        double Tax=0.3 * Amount;
        double NSSFSavings=0.05 * Amount;
        double Company=0.1 * Amount;
        double totNSSF = NSSFSavings + Company;
        double netpay= Amount - (Tax + totNSSF);

        System.out.println("Tax: "+ Tax);
        System.out.println("Personal NSSF: "+ NSSFSavings);
        System.out.println("Company NSSF: "+ Company);
        System.out.println("Net Salary: "+ netpay);
    }
}