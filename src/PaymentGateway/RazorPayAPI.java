package PaymentGateway;

public class RazorPayAPI {
    public void makePayment(String orderId, double amount) {
        System.out.println("razorpay: " + orderId + " " + amount);
    }
}
