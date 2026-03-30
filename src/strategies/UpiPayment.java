package strategies;

public class UpiPayment implements IPaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("  [UPI] Paid Rs " + amount);
        return true;
    }

    @Override
    public boolean refund(double amount) {
        System.out.println("  [UPI] Refunded Rs " + amount);
        return true;
    }
}
