package strategies;

public class DebitCardPayment implements IPaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("  [DebitCard] Paid Rs " + amount);
        return true;
    }

    @Override
    public boolean refund(double amount) {
        System.out.println("  [DebitCard] Refunded Rs " + amount);
        return true;
    }
}
