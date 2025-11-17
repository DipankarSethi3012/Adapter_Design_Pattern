package PaymentGateway;

public class Main {
    public static void main(String[] args) {
        PaymentGateway paymentGateway = PaymentFactory.getMethod("razorPay");
        CheckoutService checkoutService = new CheckoutService(paymentGateway);
        checkoutService.pay("2", 2000.23);
    }
}
