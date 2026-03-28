package bankaccount;

public class bankaccount_c {

    private double balance;

    public bankaccount_c(double initialBalance) {
        if (initialBalance >= 0) {
            balance = initialBalance;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successfull");
        } else {
            System.out.println("Invalid deposit amount.");
        }

    }

    public void widthraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Widthrawal Successfull.");
        } else {
            System.out.println("Invalid Widthrawal");
        }
    }

    public double getBalance() {
        return balance;
    }

}
