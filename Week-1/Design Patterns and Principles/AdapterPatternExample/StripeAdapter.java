package AdapterPatternExample;
class StripeAdapter implements PaymentProcessor {

    private StripeGateway gateway;

    public StripeAdapter() {
        gateway = new StripeGateway();
    }

    @Override
    public void processPayment(double amount) {
        gateway.pay(amount);
    }
}