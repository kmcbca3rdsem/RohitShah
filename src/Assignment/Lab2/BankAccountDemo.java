package Assignment.Lab2;

class BankAccount{
    String accountNumber;
    double balance;

    void deposit(double amount){
        balance=balance+amount;
    }

    void withdraw(double amount){
        balance=balance-amount;
    }

    void displayBalance(){
        System.out.println("Balance: "+balance);
    }
}

public class BankAccountDemo{
    public static void main(String[] args){
        BankAccount b1=new BankAccount();

        b1.accountNumber="123456789";
        b1.balance=10000;

        b1.deposit(5000);
        b1.withdraw(2000);
        b1.displayBalance();
    }
}
