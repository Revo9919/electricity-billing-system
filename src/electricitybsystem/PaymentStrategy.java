package electricitybsystem;

/**
 * Strategy interface for different payment methods
 */
public interface PaymentStrategy {
    /**
     * Process a payment using the specific payment method
     * @param amount The amount to pay
     * @param paymentDetails Details specific to the payment method (e.g., card number, account details)
     * @return true if payment was successful, false otherwise
     */
    boolean pay(float amount, String paymentDetails);
    
    /**
     * Get the name of the payment method
     * @return The name of the payment method (e.g., "Credit Card", "Cash")
     */
    String getMethodName();
    
    /**
     * Validate the payment details before processing
     * @param paymentDetails The details to validate
     * @return true if the details are valid, false otherwise
     */
    boolean validatePaymentDetails(String paymentDetails);
}
