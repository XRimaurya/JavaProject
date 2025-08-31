 import java.util.*;

// Class to represent the user's ATM
class BankAccount {
    private double accountBalance;
    
    public BankAccount (double initialBalance) { //constructor
        this.accountBalance = initialBalance;
    }
    // for check balance
    public double getBalance() {
        return accountBalance;
    }
    // for the deposit
    public void deposit(double amount) {
        if (amount > 0) {
            accountBalance += amount;
        }
    }
    // for the withdraw
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            return true;
        } else {
        return false;
    }
}
}

// Class to represent the ATM machine
class ATM {
    private BankAccount userAccount;
   private final int PIN=2345;
    private Scanner sc;
    
    public ATM(BankAccount account , Scanner scanner) { //constructor
        this.userAccount = account;
        this.sc=scanner;
        enterpin();
       // validatePin(PIN);
    }
    //enter pin
    private void enterpin(){
        System.out.println("Enter pin:");
        int enterthepin = sc.nextInt();
        if(enterthepin == PIN){
            run();
        } else {
            System.out.println("Invalid pin.Try again");
        }
    }
   /*public boolean validatePin(int enteredPin) {
        return enteredPin == PIN;
    }  */ 
    public void showMenu() {
        System.out.println("\n=== ATM Menu ===");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.print("Please choose an option: ");
    }
    
    public void run() {
        while(true){
            showMenu();
        System.out.println("Welcome to the ATM!");
            int choice = sc.nextInt();

            
            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
       }
    }
    private void checkBalance() {
        double balance = userAccount.getBalance();
        System.out.printf("Your current balance is:" + balance);
    }
    
    private void depositMoney() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();//user enter
        if (amount <= 0) { //for negative value
            System.out.println("Invalid amount. Please enter a positive value.");
            return;
        }
        
        userAccount.deposit(amount);
        System.out.printf("amount has been deposited successfully.%n", amount);
        checkBalance();
    }
    
    private void withdrawMoney() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (amount <= 0 && amount > userAccount.getBalance()) {
            System.out.println("Insufficient amount or Please enter a positive value.");
            return;
        }
        
        boolean success = userAccount.withdraw(amount);
        if (success) {
            System.out.printf("Please take your cash:%f", amount);
            checkBalance();
        } else {
            System.out.println("Insufficient funds. Withdrawal failed.");
        }
    }
}

// Main class to run the ATM application
public class ATMSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Create a bank account with an initial balance of $1000
        BankAccount account = new BankAccount(1000.0);
        // Create an ATM connected to the bank account
        ATM atm = new ATM(account,scanner);
        scanner.close();      
    }
}
/*public class ATMService {
    private final int PIN = 2345;
    private BankAccount account;

    public ATMService(BankAccount account) {
        this.account = account;
    }

    public boolean validatePin(int enteredPin) {
        return enteredPin == PIN;
    }

    public double getBalance() {
        return account.getBalance();
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            account.deposit(amount);
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        return account.withdraw(amount);
    }
}*/