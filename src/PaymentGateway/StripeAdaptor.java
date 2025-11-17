package PaymentGateway;

public class StripeAdaptor implements PaymentGateway{
    private final StripeAPI stripeAPI; //

    StripeAdaptor(StripeAPI stripeAPI) {
        this.stripeAPI = stripeAPI;
    }
    @Override
    public void pay(String orderId, double amount) {
        stripeAPI.doPayment(orderId, amount);
    }
}

//we choose to use final, because once assigned in constructor can't be reassigned
//Consistency: Adapter always talks to the same API instance
//Safety: Prevents accidental reassignment -> fewer bugs
//Thread safety: Stable reference in concurrent environments