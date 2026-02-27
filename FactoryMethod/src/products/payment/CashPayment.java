package pharmacy.products.payment;

public class CashPayment implements Payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing cash payment of $" + amount + " at checkout in physical store.");
    }
    
    public String getPaymentConfirmation(double amount) {
        return "Receipt: Cash payment of $" + amount + " successful at checkout.";
    }
}
