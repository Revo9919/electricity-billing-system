package electricitybsystem;

/**
 * Strategy pattern interface for different bill calculation methods
 */
public interface CalculatorStrategy {
    /**
     * Calculates the bill amount based on meter reading and rate
     * @param meterReading Current reading from the meter
     * @param rate Rate per unit of electricity
     * @param extraCharges Any additional charges to be added
     * @param discount Any discount to be applied
     * @param tax Tax percentage to be applied
     * @return The calculated bill amount
     */
    float calculate(float meterReading, float rate, float extraCharges, float discount, float tax);
}
