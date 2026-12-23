/*
 * Active Meter State implementation
 */
package electricitybsystem;

/**
 * Active state for the Meter class
 * This state allows normal meter operations
 */
public class ActiveMeterState implements MeterState {
    
    /**
     * Read the meter in active state
     * @param meter The meter to read
     * @return The current meter reading
     */
    @Override
    public float readMeter(Meter meter) {
        // In active state, we can read the meter normally
        return meter.getMeterReading();
    }
    
    /**
     * Activate the meter
     * @param meter The meter to activate
     */
    @Override
    public void activate(Meter meter) {
        // Already active, do nothing
        System.out.println("Meter #" + meter.getMeterID() + " is already active.");
    }
    
    /**
     * Deactivate the meter
     * @param meter The meter to deactivate
     */
    @Override
    public void deactivate(Meter meter) {
        // Change state to inactive
        meter.setState(new InactiveMeterState());
        System.out.println("Meter #" + meter.getMeterID() + " has been deactivated.");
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
        return "Active";
    }
}
