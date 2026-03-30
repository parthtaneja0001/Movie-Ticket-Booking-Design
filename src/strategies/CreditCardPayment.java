package strategies;

public class CreditCardPayment implements IPaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("  [CreditCard] Paid Rs " + amount);
        return true;
    }

    @Override
    public boolean refund(double amount) {
        System.out.println("  [CreditCard] Refunded Rs " + amount);
        return true;
    }
}
