package electricitybsystem;

/**
 * State interface for Meter State pattern implementation
 */
public interface MeterState {
    /**
     * Read the meter in its current state
     * @param meter The meter to read
     * @return The reading value or a status code
     */
    float readMeter(Meter meter);
    
    /**
     * Activate the meter
     * @param meter The meter to activate
     */
    void activate(Meter meter);
    
    /**
     * Deactivate the meter
     * @param meter The meter to deactivate
     */
    void deactivate(Meter meter);
    
    /**
     * Put the meter in maintenance mode
     * @param meter The meter to maintain
     */
    void maintenance(Meter meter);
    
    /**
     * Get the state name
     * @return The name of the current state
     */
    String getStateName();
}
