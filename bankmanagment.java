import java.util.*;

abstract class Account {

    private String accountNumber;
    private String holderName;
    protected double balance;

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited Successfully");
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }

    public abstract void withdraw(double amount);

    public void display() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 500;

    public SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    public void withdraw(double amount) {
        if(amount > 0 && balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Minimum Balance Requirement Not Met");
        }
    }
}

class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 1000;

    public CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    public void withdraw(double amount) {
        if(amount > 0 && balance - amount >= -OVERDRAFT_LIMIT) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Overdraft Limit Exceeded");
        }
    }
}

class Bank {

    private HashMap<String, Account> accounts = new HashMap<>();
    private ArrayList<Account> accountList = new ArrayList<>();

    public void createAccount(Account account) {
        if(accounts.containsKey(account.getAccountNumber())) {
            System.out.println("Account Number Already Exists");
            return;
        }
        accounts.put(account.getAccountNumber(), account);
        accountList.add(account);
        System.out.println("Account Created Successfully");
    }

    public Account getAccount(String accNo) {
        return accounts.get(accNo);
    }

    public void transfer(String fromAcc, String toAcc, double amount) {

        Account sender = accounts.get(fromAcc);
        Account receiver = accounts.get(toAcc);

        if(sender == null || receiver == null) {
            System.out.println("Invalid Account Number");
            return;
        }

        if(amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        double beforeBalance = sender.getBalance();
        sender.withdraw(amount);

        if(sender.getBalance() < beforeBalance) {
            receiver.deposit(amount);
            System.out.println("Transfer Completed");
        }
    }

    public void displayAllAccounts() {
        if(accountList.isEmpty()) {
            System.out.println("No Accounts Found");
            return;
        }

        for(Account acc : accountList) {
            acc.display();
            System.out.println("---------------------");
        }
    }
}

public class bankmanagment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while(true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Transfer");
            System.out.println("5.View Account");
            System.out.println("6.View All Accounts");
            System.out.println("7.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    System.out.println("1.Savings 2.Current");
                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Account Number: ");
                    String accNo = sc.nextLine();

                    System.out.print("Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Initial Balance: ");
                    double balance = sc.nextDouble();

                    Account account;

                    if(type == 1)
                        account = new SavingsAccount(accNo, name, balance);
                    else
                        account = new CurrentAccount(accNo, name, balance);

                    bank.createAccount(account);
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    String dAcc = sc.nextLine();

                    Account depositAcc = bank.getAccount(dAcc);
                    if(depositAcc == null) {
                        System.out.println("Account Not Found");
                        break;
                    }

                    System.out.print("Amount: ");
                    double dAmt = sc.nextDouble();
                    depositAcc.deposit(dAmt);
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    String wAcc = sc.nextLine();

                    Account withdrawAcc = bank.getAccount(wAcc);
                    if(withdrawAcc == null) {
                        System.out.println("Account Not Found");
                        break;
                    }

                    System.out.print("Amount: ");
                    double wAmt = sc.nextDouble();
                    withdrawAcc.withdraw(wAmt);
                    break;

                case 4:
                    System.out.print("From Account: ");
                    String from = sc.nextLine();
                    System.out.print("To Account: ");
                    String to = sc.nextLine();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    bank.transfer(from, to, amt);
                    break;

                case 5:
                    System.out.print("Account Number: ");
                    String viewAcc = sc.nextLine();

                    Account acc = bank.getAccount(viewAcc);
                    if(acc == null)
                        System.out.println("Account Not Found");
                    else
                        acc.display();
                    break;

                case 6:
                    bank.displayAllAccounts();
                    break;

                case 7:
                    System.out.println("Thank You");
                    System.exit(0);
            }
        }
    }
}