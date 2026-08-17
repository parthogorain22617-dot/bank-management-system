public class Bank {
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(String bankName , int userId , String userName , long accountNumber , String accountType, double balance){
            this.bankName = bankName;
            this.userId = userId;
            this.userName = userName;
            this.accountNumber = accountNumber;
            this.accountType = accountType;
            this.balance = balance;
     }
        void displayBankDetails() {
            System.out.println(bankName);
        }

        void displayUserDetails() {
            System.out.println(userId);
            System.out.println(userName);
        }
        
        void displayAccountDetails() {
            System.out.println(accountNumber);
            System.out.println(accountType);
            System.out.println(balance);    
        }

        String createAccountSummary() {
            String accountSummary = "Bank name: " + bankName + "\nuserName: " + userName + "\nAccountNumber +" + accountNumber + "\nAccount Type: " + accountType + "\nBalance :" + balance;
            return accountSummary; 
        }

        boolean hasMinimumBalance(double minimumBalance){
            boolean result = false;
            if(balance >= minimumBalance) result = true;
            return result;
        }

}
