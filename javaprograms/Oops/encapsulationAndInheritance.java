package Oops;

class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String message){
        super(message);
    }
}
class BankAccount {
    private String AccountNo;
    private double balance;

    BankAccount(String AccoutnNo, double balance) {
        this.AccountNo=AccoutnNo;
        this.balance=balance;
    }
    void deposit(double amount){
        balance=balance+amount;
        System.out.println("Balance after Deposit:"+balance);
    }
    void withdraw(double amount) throws InsufficientBalanceException{
        if(amount>balance){
            throw new InsufficientBalanceException("Insufficient Balance");
        }else {
            balance=balance-amount;
        }
    }
    double getBalance(){
        return balance;
    }
}

public class encapsulationAndInheritance{
    public static void main(String[] args){
        BankAccount b=new BankAccount("12345",5000);
        b.deposit(500);
        try {
            b.withdraw(500);
            b.withdraw(5000);
        }catch (InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Balance"+b.getBalance());
    }
}
