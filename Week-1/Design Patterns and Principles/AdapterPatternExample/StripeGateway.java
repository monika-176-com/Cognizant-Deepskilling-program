package AdapterPatternExample;
class StripeGateway {

    public void pay(double amount) {
        System.out.println("Payment of ₹" + amount + " processed through Stripe.");
    }
}
