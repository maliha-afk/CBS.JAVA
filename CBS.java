import java.util.ArrayList;
import java.util.Scanner;

class bankaccount {
    private String accountholder;
    private int accountNumber;
    private double balance;

    public bankaccount(String accountholder, int accountNumber, double balance) {
        this.accountholder = accountholder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountholder() {
        return accountholder;
    }
    public int getAccountNumber() {
        return accountNumber;
    }       
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance= balance+ amount;
            System.out.println("Deposit successful. New balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }


    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        } else {
            System.out.println("⚠ INVALID REQUEST ⚠");
        }
    }
    
    public void displayDetails() {
        System.out.println("Account Holder: " + accountholder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}


class banksystem {
    private ArrayList<bankaccount> accounts = new ArrayList<>();

    public void createAccount(String name, int number, double balance) {
        bankaccount newAccount = new bankaccount(name, number, balance);
        accounts.add(newAccount);
        System.out.println("Account created successfully");

    }

    public void findAccount(int accountNumber) {
        String Myaccountnum= String.valueOf(accountNumber);
        for (bankaccount account : accounts) {
            if (String.valueOf(account.getAccountNumber().equals(accountNumber))) {
                return account;
            }
        }
        return null;

    }
}

public class CBS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        banksystem bank = new banksystem();

        while(true){
            System.out.println("Welcome to the Codingal banking System");
            System.out.println("1. Create Account\n 2.Deposit\n 3.Withdraw\n 4.Display Account Details\n 5.Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            if(choice == 1) {
                System.out.print("Enter account holder name: ");
                String name = scanner.next();

                System.out.print("Enter account number: ");
                int number = scanner.nextInt();

                System.out.print("Enter initial balance: ");
                double balance = scanner.nextDouble();

                bank.createAccount(name, number, balance);
            }

            else if(choice == 2) {
                System.out.print("Enter account number: ");
                int accountNumber = scanner.nextInt();
                bankaccount account = bank.findAccount(accountNumber);
                if (account != null) {
                    System.out.print("Enter deposit amount: ");
                    double amount = scanner.nextDouble();
                    account.deposit(amount);
                }
                else {
                    System.out.println("Account not found.");
                }

            else if(choice == 3) {
                System.out.print("Enter account number: ");
                int accountNumber = scanner.nextInt();
                bankaccount account = bank.findAccount(accountNumber);
                if (account != null) {
                    System.out.print("Enter deposit amount: ");
                    double amount = scanner.nextDouble();
                    account.withdraw(amount);
                }
                else {
                    System.out.println("Account not found.");

                }

            } else if(choice == 4) {
                System.out.print("Enter account number: ");
                int accountNumber = scanner.nextInt();
                bankaccount account = bank.findAccount(accountNumber);
                if (account != null) {
                    account.displayDetails();
                }
                else {
                    System.out.println("Account not found.");
                }

            } else if(choice == 5) {
                break;



        }
    
    }
}
    }}
