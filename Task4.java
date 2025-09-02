import java.util.Scanner;

class Bankaccount {
    private double balance;
    public Bankaccount(double initialbal) {
        if (initialbal >= 0) {
            this.balance = initialbal;
        } else {
            this.balance = 0;
            System.out.println("Invalid initial balance. Set to 0.");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Successfully deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient Amount balance. Transaction failed.");
        } else {
            balance -= amount;
            System.out.println("Yes! Your Amount Successfully withdrawn: " + amount);
        }
    }

    public double getBalance() {
        return balance;
    }
}

class ATM {
    private Bankaccount account;
    private Scanner sc;

    public ATM(Bankaccount account) {
        this.account = account;
        this.sc = new Scanner(System.in);
    }

    public void show() {
        int choice;
        do {
            System.out.println("\n------ATM OPTIONS------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Exit");
            System.out.print("Enter your Option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: " + account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM.");
                    break;
                default:
                    System.out.println("Invalid Option. Please try again.");
            }
        } while (choice != 4);
    }
}

public class Task4{
    public static void main(String[] args) {
        Bankaccount userAccount = new Bankaccount(5000.0);
        ATM atm = new ATM(userAccount);
        atm.show();
    }
}
