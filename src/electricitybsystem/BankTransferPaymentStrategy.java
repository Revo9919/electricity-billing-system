/*
 * Bank Transfer Payment Strategy implementation
 */
package electricitybsystem;

import java.util.logging.Logger;
import java.util.regex.Pattern;

/**
 * Bank Transfer payment strategy implementation
 */
public class BankTransferPaymentStrategy implements PaymentStrategy {
    
    private static final Logger LOGGER = Logger.getLogger(BankTransferPaymentStrategy.class.getName());
    
    // Regex pattern for account number validation
    private static final Pattern ACCOUNT_NUMBER_PATTERN = Pattern.compile("^\\d{10,12}$");
    
    /**
     * Process a payment using bank transfer
     * @param amount The amount to pay
     * @param paymentDetails Details specific to the payment method
     *                      (expected format: "accountNumber,accountHolderName,bankName")
     * @return true if payment was successful, false otherwise
     */
    @Override
    public boolean pay(float amount, String paymentDetails) {
        if (!validatePaymentDetails(paymentDetails)) {
            return false;
        }
        
        // Split the payment details
        String[] details = paymentDetails.split(",");
        String accountNumber = details[0];
        String accountHolderName = details[1];
        String bankName = details[2];
        
        // In a real implementation, this would connect to a banking API
        // For simulation purposes, we'll assume the payment is successful
        LOGGER.info("Processing bank transfer payment of $" + amount);
        LOGGER.info("Payment processed successfully via " + bankName + 
                    " for account ending with " + accountNumber.substring(accountNumber.length() - 4));
        
        return true;
    }
    
    /**
     * Get the name of the payment method
     * @return The name of the payment method
     */
    @Override
    public String getMethodName() {
        return "Bank Transfer";
    }
    
    /**
     * Validate the bank transfer details
     * @param paymentDetails The details to validate
     *                      (expected format: "accountNumber,accountHolderName,bankName")
     * @return true if the details are valid, false otherwise
     */
    @Override
    public boolean validatePaymentDetails(String paymentDetails) {
        try {
            String[] details = paymentDetails.split(",");
            
            if (details.length < 3) {
                LOGGER.warning("Invalid payment details format. Expected: accountNumber,accountHolderName,bankName");
                return false;
            }
            
            String accountNumber = details[0];
            String accountHolderName = details[1];
            String bankName = details[2];
            
            // Validate account number (10-12 digits)
            if (!ACCOUNT_NUMBER_PATTERN.matcher(accountNumber).matches()) {
                LOGGER.warning("Invalid account number format. Must be 10-12 digits.");
                return false;
            }
            
            // Validate account holder name (not empty)
            if (accountHolderName.trim().isEmpty()) {
                LOGGER.warning("Account holder name cannot be empty.");
                return false;
            }
            
            // Validate bank name (not empty)
            if (bankName.trim().isEmpty()) {
                LOGGER.warning("Bank name cannot be empty.");
                return false;
            }
            
            return true;
        } catch (Exception e) {
            LOGGER.severe("Error validating payment details: " + e.getMessage());
            return false;
        }
    }
}
