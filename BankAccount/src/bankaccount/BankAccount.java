package bankaccount;

import bankaccount.bankaccount_c;

public class BankAccount {

    public static void main(String[] args) {
        bankaccount_c account = new bankaccount_c(1000);
        account.deposit(500);
        account.widthraw(200);
        account.widthraw(300);
        System.out.println("Current Balance: " + account.getBalance());
    }

}
