package StrategyPatternExample;

public class StrategyTest {

    public static void main(String[] args) {

        PaymentContext payment = new PaymentContext();

        payment.setPaymentStrategy(new CreditCardPayment());
        payment.makePayment(2500);

        payment.setPaymentStrategy(new PayPalPayment());
        payment.makePayment(4500);
    }
}