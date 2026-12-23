/*
 * Credit Card Payment Strategy implementation
 */
package electricitybsystem;

import java.util.logging.Logger;
import java.util.regex.Pattern;

/**
 * Credit Card payment strategy implementation
 */
public class CreditCardPaymentStrategy implements PaymentStrategy {
    
    private static final Logger LOGGER = Logger.getLogger(CreditCardPaymentStrategy.class.getName());
    
    // Regex pattern for credit card validation
    private static final Pattern CARD_NUMBER_PATTERN = Pattern.compile("^\\d{16}$");
    private static final Pattern CVV_PATTERN = Pattern.compile("^\\d{3}$");
    private static final Pattern EXPIRY_PATTERN = Pattern.compile("^(0[1-9]|1[0-2])/\\d{2}$");
    
    /**
     * Process a payment using credit card
     * @param amount The amount to pay
     * @param paymentDetails Details specific to the payment method
     *                      (expected format: "cardNumber,cvv,expiry,cardHolderName")
     * @return true if payment was successful, false otherwise
     */
    @Override
    public boolean pay(float amount, String paymentDetails) {
        if (!validatePaymentDetails(paymentDetails)) {
            return false;
        }
        
        // Split the payment details
        String[] details = paymentDetails.split(",");
        String cardNumber = details[0];
        String cvv = details[1];
        String expiry = details[2];
        String cardHolderName = details[3];
        
        // In a real implementation, this would connect to a payment gateway
        // For simulation purposes, we'll assume the payment is successful
        LOGGER.info("Processing credit card payment of $" + amount);
        LOGGER.info("Payment processed successfully for card ending with " + 
                    cardNumber.substring(cardNumber.length() - 4));
        
        return true;
    }
    
    /**
     * Get the name of the payment method
     * @return The name of the payment method
     */
    @Override
    public String getMethodName() {
        return "Credit Card";
    }
    
    /**
     * Validate the credit card details
     * @param paymentDetails The details to validate 
     *                      (expected format: "cardNumber,cvv,expiry,cardHolderName")
     * @return true if the details are valid, false otherwise
     */
    @Override
    public boolean validatePaymentDetails(String paymentDetails) {
        try {
            String[] details = paymentDetails.split(",");
            
            if (details.length < 4) {
                LOGGER.warning("Invalid payment details format. Expected: cardNumber,cvv,expiry,cardHolderName");
                return false;
            }
            
            String cardNumber = details[0];
            String cvv = details[1];
            String expiry = details[2];
            String cardHolderName = details[3];
            
            // Validate card number (16 digits)
            if (!CARD_NUMBER_PATTERN.matcher(cardNumber).matches()) {
                LOGGER.warning("Invalid card number format. Must be 16 digits.");
                return false;
            }
            
            // Validate CVV (3 digits)
            if (!CVV_PATTERN.matcher(cvv).matches()) {
                LOGGER.warning("Invalid CVV format. Must be 3 digits.");
                return false;
            }
            
            // Validate expiry date (MM/YY)
            if (!EXPIRY_PATTERN.matcher(expiry).matches()) {
                LOGGER.warning("Invalid expiry date format. Must be MM/YY.");
                return false;
            }
            
            // Validate card holder name (not empty)
            if (cardHolderName.trim().isEmpty()) {
                LOGGER.warning("Card holder name cannot be empty.");
                return false;
            }
            
            return true;
        } catch (Exception e) {
            LOGGER.severe("Error validating payment details: " + e.getMessage());
            return false;
        }
    }
}
