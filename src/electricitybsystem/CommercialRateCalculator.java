/*
 * Commercial Rate Calculator Strategy
 */
package electricitybsystem;

/**
 * Commercial rate calculator strategy
 * Implements different rates for commercial customers
 */
public class CommercialRateCalculator implements CalculatorStrategy {
    
    // Rates for commercial customers
    private static final float BASE_RATE = 0.14f;
    private static final float DEMAND_CHARGE_RATE = 10.0f; // per kW of peak demand
    private static final float TIME_OF_USE_MULTIPLIER = 1.5f; // for peak hours
    
    /**
     * Calculates bill amount based on commercial rates including demand charges
     * 
     * @param meterReading Current reading from the meter
     * @param rate Base rate per unit of electricity
     * @param extraCharges Any additional charges to be added (including demand charges)
     * @param discount Any discount to be applied
     * @param tax Tax percentage to be applied
     * @return The calculated bill amount
     */
    @Override
    public float calculate(float meterReading, float rate, float extraCharges, float discount, float tax) {
        // Calculate the base amount
        float baseAmount = meterReading * BASE_RATE;
        
        // Apply extra charges (including demand charges)
        float totalAmount = baseAmount + extraCharges;
        
        // Apply discount (as a percentage)
        totalAmount = totalAmount - (totalAmount * discount / 100);
        
        // Apply tax (as a percentage)
        totalAmount = totalAmount + (totalAmount * tax / 100);
        
        return totalAmount;
    }
    
    /**
     * Calculate demand charge based on peak demand
     * @param peakDemandKW The peak demand in kilowatts
     * @return The demand charge amount
     */
    public float calculateDemandCharge(float peakDemandKW) {
        return peakDemandKW * DEMAND_CHARGE_RATE;
    }
    
    /**
     * Calculate time-of-use adjusted amount
     * @param meterReading The meter reading
     * @param peakHoursPercentage Percentage of usage during peak hours
     * @return The time-of-use adjusted amount
     */
    public float calculateTimeOfUseAmount(float meterReading, float peakHoursPercentage) {
        float peakHoursUsage = meterReading * (peakHoursPercentage / 100);
        float offPeakUsage = meterReading - peakHoursUsage;
        
        return (peakHoursUsage * BASE_RATE * TIME_OF_USE_MULTIPLIER) + 
               (offPeakUsage * BASE_RATE);
    }
}
