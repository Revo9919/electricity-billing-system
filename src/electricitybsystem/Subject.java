package electricitybsystem;

/**
 * Subject interface for the Observer design pattern
 * Used for notification system
 */
public interface Subject {
    /**
     * Register an observer to receive notifications
     * @param observer The observer to register
     */
    void registerObserver(Observer observer);
    
    /**
     * Remove an observer from notifications list
     * @param observer The observer to remove
     */
    void removeObserver(Observer observer);
    
    /**
     * Notify all registered observers
     * @param message The message to send to observers
     */
    void notifyObservers(String message);
}
