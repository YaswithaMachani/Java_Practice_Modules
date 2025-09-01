class Account {
    protected String accountHolder; // Protected access modifier
    protected double balance;

    // Constructor
    Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;// 'this' refers to the current object's account holder
        this.balance = initialBalance;// 'this' refers to the current object's balance
    }
    // Method to deposit money
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: $" + amount);
    }
    // Method to withdraw money
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } 
        else {
            System.out.println("Insufficient balance!");
        }
    }

    // Overridden method to display account details
    public void displayAccountInfo() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
    }
}

class SavingsAccount extends Account {
    private double interestRate; // Private access modifier

    // Constructor
    SavingsAccount(String accountHolder, double initialBalance, double interestRate) {
        super(accountHolder, initialBalance); // Calls the constructor of Account
        this.interestRate = interestRate; // 'this' refers to the current object's interest rate
    }

    // Overriding display method to include interest rate
    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo(); // Calls the display method from Account
        System.out.println("Interest Rate: " + interestRate + "%");
    }

    // Method to apply interest
    public void applyInterest() {
        double interest = (balance * interestRate) / 100;
        deposit(interest); // Reusing the deposit method
        System.out.println("Interest applied: $" + interest);
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit; // Private access modifier

    // Constructor
    CurrentAccount(String accountHolder, double initialBalance, double overdraftLimit) {
        super(accountHolder, initialBalance); // Calls the constructor of Account
        this.overdraftLimit = overdraftLimit; // 'this' refers to the current object's overdraft limit
    }

    // Overriding withdraw method to include overdraft functionality
    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount + " (including overdraft)");
        } else {
            System.out.println("Insufficient balance and overdraft limit!");
        }
    }
}

// Test class
public class BankingTest {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount("Alice", 1000, 5);
        CurrentAccount current = new CurrentAccount("Bob", 500, 200);

        // Display account info
        savings.displayAccountInfo();
        savings.deposit(200);
        savings.applyInterest();
        savings.withdraw(100);
        savings.displayAccountInfo();

        System.out.println();

        current.displayAccountInfo();
        current.withdraw(600);
        current.withdraw(100);
        current.displayAccountInfo();
    }
}
