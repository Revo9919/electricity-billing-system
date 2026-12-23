/*
 * Maintenance Meter State implementation
 */
package electricitybsystem;

/**
 * Maintenance state for the Meter class
 * This state indicates the meter is being serviced
 */
public class MaintenanceMeterState implements MeterState {
    
    /**
     * Read the meter in maintenance state
     * @param meter The meter to read
     * @return -2 to indicate maintenance state
     */
    @Override
    public float readMeter(Meter meter) {
        // In maintenance state, we can read for test purposes
        System.out.println("Meter #" + meter.getMeterID() + " is in maintenance mode. Reading is for diagnostic purposes only.");
        return -2; // Special value indicating maintenance state
    }
    
    /**
     * Activate the meter
     * @param meter The meter to activate
     */
    @Override
    public void activate(Meter meter) {
        // Change state to active
        meter.setState(new ActiveMeterState());
        System.out.println("Meter #" + meter.getMeterID() + " maintenance completed. Meter is now active.");
    }
    
    /**
     * Deactivate the meter
     * @param meter The meter to deactivate
     */
    @Override
    public void deactivate(Meter meter) {
        // Change state to inactive
        meter.setState(new InactiveMeterState());
        System.out.println("Meter #" + meter.getMeterID() + " maintenance completed. Meter is now inactive.");
    }
    
    /**
     * Put the meter in maintenance mode
     * @param meter The meter to maintain
     */
    @Override
    public void maintenance(Meter meter) {
        // Already in maintenance, do nothing
        System.out.println("Meter #" + meter.getMeterID() + " is already in maintenance mode.");
    }
    
    /**
     * Get the state name
     * @return The name of the current state
     */
    @Override
    public String getStateName() {
        return "Maintenance";
    }
}
