package week7_ecommerce_backend.exception;

public class PaymentFailedException
        extends RuntimeException {

    public PaymentFailedException(String message) {
        super(message);
    }

}