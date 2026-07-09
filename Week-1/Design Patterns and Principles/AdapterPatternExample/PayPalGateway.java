package AdapterPatternExample;
class PayPalGateway {

    public void makePayment(double amount) {
        System.out.println("Payment of ₹" + amount + " processed through PayPal.");
    }
}