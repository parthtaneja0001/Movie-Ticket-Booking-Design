package services;

import enums.PaymentMethod;
import enums.PaymentStatus;
import models.Booking;
import models.Payment;
import strategies.*;

import java.util.UUID;

// SRP: only handles payment processing
// OCP: new payment methods added via IPaymentStrategy without modifying this class
public class PaymentService {

    private final IPaymentStrategy paymentStrategy;

    public PaymentService(IPaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public boolean processPayment(Booking booking) {
        Payment payment = new Payment(
                UUID.randomUUID().toString(),
                booking.getAmount(),
                getMethodFromStrategy()
        );

        boolean success = paymentStrategy.pay(booking.getAmount());
        payment.setStatus(success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        booking.setPayment(payment);
        return success;
    }

    public boolean refundPayment(Payment payment) {
        boolean success = paymentStrategy.refund(payment.getAmount());
        if (success) {
            payment.setStatus(PaymentStatus.FAILED); // mark as refunded
        }
        return success;
    }

    private PaymentMethod getMethodFromStrategy() {
        if (paymentStrategy instanceof UpiPayment) return PaymentMethod.UPI;
        if (paymentStrategy instanceof CreditCardPayment) return PaymentMethod.CREDIT_CARD;
        return PaymentMethod.DEBIT_CARD;
    }
}
