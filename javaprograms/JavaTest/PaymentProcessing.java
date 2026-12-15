package JavaTest;

import java.util.Arrays;
import java.util.List;

interface Refundable{
    double refund();
}
abstract class Payment{
    private String paymentId;
    private double amount;
    public Payment(String paymentId,double amount) throws IllegalArgumentException{
        this.paymentId=paymentId;
        this.amount=amount;
        if(this.amount<=0){
            throw new IllegalArgumentException("Amount must be positive");
        }
    }
    abstract double calculateFee();
    public  String receipt(){
        double fee=calculateFee();
        double total=amount+fee;
        return paymentId+" "+amount+" "+fee+" "+total;
    }
    public double getAmount(){
        return amount;
    }
}
class CreditCardPayment extends Payment implements Refundable{
    CreditCardPayment(String paymentId,double amount){
        super(paymentId, amount);
    }
    @Override
    public  double calculateFee(){
        return getAmount()*0.02;
    }

    @Override
    public double refund() {
        return getAmount();
    }
}
class UpiPayment extends Payment implements Refundable{
    UpiPayment(String paymentId, double amount){
        super(paymentId, amount);
    }
    @Override
    public  double calculateFee(){
        return 0;
    }

    @Override
    public double refund() {
        return getAmount();
    }
}
class WalletPayment extends Payment{
    WalletPayment(String paymentId, double amount){
        super(paymentId, amount);
    }
    @Override
    public  double calculateFee(){
        return 5;
    }
}

public class PaymentProcessing {
    public static void main(String[] args){
        List<Payment> payments = Arrays.asList(
                new CreditCardPayment("P101", 1000),
                new UpiPayment("P102", 500),
                new WalletPayment("P103", 200)
        );

        for (Payment payment : payments) {
            System.out.println(payment.receipt());

            if (payment instanceof Refundable) {
                Refundable r = (Refundable) payment;
                System.out.println("Refund: " + r.refund());
            }

            System.out.println(payment);
        }
    }
}
