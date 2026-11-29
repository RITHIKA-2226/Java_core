import java.util.Scanner;

class BankAccount {
    int accountNumber;
    double balance;
    BankAccount(int accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    double calculateFinalBalance(){
        return balance;
    }
}
class SavingsAccount extends BankAccount{
    double interestRate;
    SavingsAccount(int accountNumber, double balance, double interestRate){
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }
    @Override 
    double calculateFinalBalance(){
        double finalBalance = balance + (balance * interestRate / 100);
        return finalBalance;
    }
}
class CurrentAccount extends BankAccount{
    double overdraftLimit;
    CurrentAccount(int accountNumber, double balance, double overdraftLimit){
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }
    @Override
    double calculateFinalBalance(){
        double availableAmount = balance + overdraftLimit;
        return availableAmount;
    }
}
class Main{
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int accountType = sc.nextInt();
        int accountNumber = sc.nextInt();
        double balance = sc.nextDouble();
        BankAccount account = null;
        if (accountType == 1) {
            double interestRate = sc.nextDouble();
            account = new SavingsAccount(
                accountNumber, balance, interestRate
            );
        } 
        else if (accountType == 2) {
            double overdraftLimit = sc.nextDouble();
            account = new CurrentAccount(
                accountNumber, balance, overdraftLimit
            );
        }
        double finalBalance = account.calculateFinalBalance();
        System.out.printf("%.2f", finalBalance);
    }
}
