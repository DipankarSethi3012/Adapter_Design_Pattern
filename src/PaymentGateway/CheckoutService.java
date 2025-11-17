package PaymentGateway;

public class CheckoutService {
    private final PaymentGateway paymentGateway;

    CheckoutService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void pay(String orderId, double amount) {
        paymentGateway.pay(orderId, amount);
    }

}
