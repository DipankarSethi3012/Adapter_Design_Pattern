package PaymentGateway;

public class PayUPayment implements PaymentGateway {

    @Override
    public void pay(String orderId, double amount) {
        System.out.println("orderId: " + orderId + " amount: " + amount + " payu");
    }


}
