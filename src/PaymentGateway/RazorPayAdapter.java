package PaymentGateway;

public class RazorPayAdapter implements PaymentGateway{
    private final RazorPayAPI razorPayAPI;

    RazorPayAdapter(RazorPayAPI razorPayAPI) {
        this.razorPayAPI = razorPayAPI;
    }
    @Override
    public void pay(String orderId, double amount) {
        razorPayAPI.makePayment(orderId, amount);
    }
}
