package PaymentGateway;

public class StripeAPI {
    public void doPayment(String id, double amount) {
        System.out.println("Stripe: " + id + " " + amount);
    }
}
