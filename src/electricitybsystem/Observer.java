package electricitybsystem;

/**
 * Observer interface for the Observer design pattern
 * Used for notification system
 */
public interface Observer {
    /**
     * Update method that gets called when subject state changes
     * @param message The notification message
     * @param subject The subject that sent the notification
     */
    void update(String message, Subject subject);
}
