/*
 * Residential Rate Calculator Strategy
 */
package electricitybsystem;

/**
 * Residential rate calculator strategy
 * Implements different rates for residential customers
 */
public class ResidentialRateCalculator implements CalculatorStrategy {
    
    // Rate tiers for residential customers (kWh usage)
    private static final float TIER1_RATE = 0.12f; // 0-300 kWh
    private static final float TIER2_RATE = 0.15f; // 301-800 kWh
    private static final float TIER3_RATE = 0.18f; // 801+ kWh
    
    private static final int TIER1_LIMIT = 300;
    private static final int TIER2_LIMIT = 800;

    /**
     * Calculates bill amount based on tiered residential rates
     * 
     * @param meterReading Current reading from the meter
     * @param rate Base rate per unit of electricity (may be adjusted by tier)
     * @param extraCharges Any additional charges to be added
     * @param discount Any discount to be applied
     * @param tax Tax percentage to be applied
     * @return The calculated bill amount
     */
    @Override
    public float calculate(float meterReading, float rate, float extraCharges, float discount, float tax) {
        // Calculate the base amount based on tiered rates
        float amount = 0.0f;
        
        if (meterReading <= TIER1_LIMIT) {
            // All usage falls in tier 1
            amount = meterReading * TIER1_RATE;
        } else if (meterReading <= TIER2_LIMIT) {
            // Usage falls in tiers 1 and 2
            amount = (TIER1_LIMIT * TIER1_RATE) + 
                     ((meterReading - TIER1_LIMIT) * TIER2_RATE);
        } else {
            // Usage falls in all three tiers
            amount = (TIER1_LIMIT * TIER1_RATE) + 
                     ((TIER2_LIMIT - TIER1_LIMIT) * TIER2_RATE) +
                     ((meterReading - TIER2_LIMIT) * TIER3_RATE);
        }
        
        // Apply extra charges
        amount += extraCharges;
        
        // Apply discount (as a percentage)
        amount = amount - (amount * discount / 100);
        
        // Apply tax (as a percentage)
        amount = amount + (amount * tax / 100);
        
        return amount;
    }
}
