/*
 * Inactive Meter State implementation
 */
package electricitybsystem;

/**
 * Inactive state for the Meter class
 * This state prevents normal meter operations
 */
public class InactiveMeterState implements MeterState {
    
    /**
     * Read the meter in inactive state
     * @param meter The meter to read
     * @return -1 to indicate inactive state
     */
    @Override
    public float readMeter(Meter meter) {
        // In inactive state, we cannot read the meter
        System.out.println("Cannot read meter #" + meter.getMeterID() + " as it is inactive.");
        return -1; // Special value indicating inactive state
    }
    
    /**
     * Activate the meter
     * @param meter The meter to activate
     */
    @Override
    public void activate(Meter meter) {
        // Change state to active
        meter.setState(new ActiveMeterState());
        System.out.println("Meter #" + meter.getMeterID() + " has been activated.");
    }
    
    /**
     * Deactivate the meter
     * @param meter The meter to deactivate
     */
    @Override
    public void deactivate(Meter meter) {
        // Already inactive, do nothing
        System.out.println("Meter #" + meter.getMeterID() + " is already inactive.");
    }
    
    /**
     * Put the meter in maintenance mode
     * @param meter The meter to maintain
     */
    @Override
    public void maintenance(Meter meter) {
        // Change state to maintenance
        meter.setState(new MaintenanceMeterState());
        System.out.println("Meter #" + meter.getMeterID() + " has been put into maintenance mode.");
    }
    
    /**
     * Get the state name
     * @return The name of the current state
     */
    @Override
    public String getStateName() {
        return "Inactive";
    }
}
