package JavaTest;
class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException (String message){
        super(message);
    }
}
class Account{
    int balance;
    int id;
    Account(int id,int balance){
        this.balance=balance;
        this.id=id;
    }
    public void withdraw(int amount) throws InsufficientBalanceException {
        if(amount>balance){
            throw new InsufficientBalanceException("Insufficient balance");
        }
        balance-=amount;
    }
}
public class ExceptionHandling{
    public static void main(String[] args){
        Account a=new Account(21,20000);
        try{
            a.withdraw(1200);
            a.withdraw(112000);
        }
        catch (InsufficientBalanceException e){
            System.out.println("insufficient amount");
        }
        finally {
            System.out.println("donee");
        }
        System.out.println(a.balance);
    }
}
// throw means telling compiler to throw a exception
//throws expecting a method that will throw a exception