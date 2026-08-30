
import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner partho = new Scanner(System.in);
        System.out.print("Enter Bank Name: ");
        String bankName = partho.nextLine();
        System.out.println("Enter userid:");
        int userId = partho.nextInt();
        partho.nextLine();
        System.out.println("Enter User name: ");
        String userName = partho.nextLine();
        System.out.println("Enter account Number:");
        long accountNumber = partho.nextLong();
        partho.nextLine();
        System.out.println("Enter Account Type:");
        String accountType = partho.nextLine();
        System.out.println("Eneter Balance:");
        double balance = partho.nextDouble();
        System.out.println("Enter Minimum balance");
        double minimumBalance = partho.nextDouble();


        Bank myBank = new Bank(bankName , userId , userName ,accountNumber,accountType ,balance );

        myBank.displayBankDetails();
        myBank.displayUserDetails();
        myBank.displayAccountDetails();
        System.out.println(myBank.createAccountSummary());
        
        if(myBank.hasMinimumBalance(minimumBalance)){
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }
        System.out.println("Partho");

    }
}
