package PaymentGateway;

public class PaymentFactory {
    public static PaymentGateway  getMethod(String choice) {
        if(choice.equalsIgnoreCase("razorpay")) {
            return new RazorPayAdapter(new RazorPayAPI());
        }
        else if(choice.equalsIgnoreCase("stripe")) {
            return new StripeAdaptor(new StripeAPI());
        } else if(choice.equalsIgnoreCase("payu")) {
            return new PayUPayment();
        }

        throw new IllegalArgumentException(choice + " is not valid");
    }
}
