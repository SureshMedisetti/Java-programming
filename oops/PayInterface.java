package oops;

interface Payment{
    void pay(double amount);
}

class CreditCardPayment implements Payment{
    String cardNumber;
    CreditCardPayment(String cardNumber){
        this.cardNumber=cardNumber;
    }
    @Override
    public void pay(double amount){
        String maskedCardNumber = "XXXX-XXXX-XXXX-"+cardNumber.substring(cardNumber.length()-4);
        System.out.println("--Credit Card Payment--");
        System.out.println("Card Number : "+maskedCardNumber);
        System.out.println("Amount paid : ₹"+amount);
    }
}
class UPIPayment implements Payment{
    long upiId;
    UPIPayment(long upiId){
        this.upiId=upiId;
    }
    @Override
    public void pay(double amount){
        System.out.println("--UPI Payment--");
        System.out.println("UPI ID : "+ upiId);
        System.out.println("Amount Paid : ₹"+amount);
    }
}
class CashPayment implements Payment{
    @Override
    public void pay(double amount){
        System.out.println("--Cash Payment--");
        System.out.println("Amount paid : ₹"+amount);
        System.out.println("Amount Recieved Sucessfully");
    }
}

class PaymentProcessor {
    public static void paymentProcessor(Payment payment, double amount){
        payment.pay(amount);
    }

}
public class PayInterface {
    public static void main(String[] args) {
        Payment card = new CreditCardPayment("iweuf443egfg564");
        Payment upi = new UPIPayment(6873458453l);
        Payment cash = new CashPayment();

        PaymentProcessor.paymentProcessor(card, 75000.00);
        PaymentProcessor.paymentProcessor(upi, 23000.00);
        PaymentProcessor.paymentProcessor(cash, 1500.00);
    }
}
