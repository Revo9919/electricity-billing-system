package electricitybsystem;
import java.util.*;
public class Balance {
    private PaymentStrategy payment; // Assuming PaymentStrategy is an interface or class defined elsewhere
    private float currentBalance;
    private float rewardBalance;

    public Balance() {
        this.currentBalance = 0.0f;
        this.rewardBalance = 0.0f;
    }

    public void addAmount(float amount) {
        currentBalance += amount;
    }

    public void deductAmount(float amount) {
        if (currentBalance >= amount) {
            currentBalance -= amount;
        } else {
            throw new IllegalArgumentException("Insufficient balance");
        }
    }

    public void addAmount_Reward(float amount) {
        rewardBalance += amount;
    }

    public void deductAmount_Reward(float amount) {
        if (rewardBalance >= amount) {
            rewardBalance -= amount;
        } else {
            throw new IllegalArgumentException("Insufficient reward balance");
        }
    }

    public void viewBalance() {
        System.out.println("Current Balance: " + currentBalance);
        System.out.println("Reward Balance: " + rewardBalance);
    }

    // Setters and getters for currentBalance and rewardBalance
    public float getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(float currentBalance) {
        this.currentBalance = currentBalance;
    }

    public float getRewardBalance() {
        return rewardBalance;
    }

    public void setRewardBalance(float rewardBalance) {
        this.rewardBalance = rewardBalance;
    }

    public void setPaymentMethod(PaymentStrategy newPaymentStrategy) {
        this.payment = newPaymentStrategy;
    }

    /** Pays with the selected method and, only if the payment succeeds, adds the amount to this balance. */
    public boolean chargeBalance(float amount, String paymentDetails) {
        if (payment == null) {
            throw new IllegalStateException("Choose a payment method first");
        }
        if (!(amount > 0)) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        boolean paid = payment.pay(amount, paymentDetails);
        if (paid) {
            addAmount(amount);
        }
        return paid;
    }

    public void addBalanceBonus() {
        // Logic to add a balance bonus
    }

    public void addReward() {
        // Logic to add a reward
    }
}
