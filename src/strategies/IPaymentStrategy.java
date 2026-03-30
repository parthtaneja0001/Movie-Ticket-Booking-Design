package strategies;

public interface IPaymentStrategy {
    boolean pay(double amount);
    boolean refund(double amount);
}
