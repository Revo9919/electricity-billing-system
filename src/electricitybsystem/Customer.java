package electricitybsystem;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Customer class that implements Observer for notifications
 */
public class Customer extends User implements Observer {
    private static final Logger LOGGER = Logger.getLogger(Customer.class.getName());
    
    private Balance balance;
    private List<Bill> allBills;
    private List<String> notifications;

    public Customer(int ID, String email, String password, String fullName, char gender, int phone) {
        super(ID, email, password, fullName, gender, phone);
        this.allBills = new ArrayList<>();
        this.notifications = new ArrayList<>();
        // Initialize balance
        this.balance = new Balance();
    }
    
    /**
     * Implementation of Observer's update method
     * @param message The notification message
     * @param subject The subject sending the notification
     */
    @Override
    public void update(String message, Subject subject) {
        // Store the notification
        notifications.add(message);
        LOGGER.info("Customer ID " + getID() + " received notification: " + message);
        
        // In a real-world scenario, this could trigger an email or SMS notification
        System.out.println("Notification for customer " + getFullName() + ": " + message);
    }
    

    public void submitOpinion(String text) {
        // Logic to submit customer opinion
    }

    public void chargeForAnotherCustomer(int meter_ID, float amount) {
        // Logic to charge another customer
    }

    // Assuming setter and getters are to be implemented for each field
    // ...

    public void update(String update) {
        // Logic to update customer information
    }

    public void displayBillingHistory() {
        // Logic to display all bills
        for (Bill bill : allBills) {
            bill.viewBill();
        }
    }

    public void displayCustomerInfo() {
        // Logic to display customer info
        System.out.println("Customer ID: " + this.getID());
        System.out.println("Name: " + this.getFullName());
        // Display other relevant information
    }
    
    // Getters and Setters
    
    public Balance getBalance() {
        return balance;
    }

    public void setBalance(Balance balance) {
        this.balance = balance;
    }

    public List<Bill> getAllBills() {
        return allBills;
    }

    public void setAllBills(List<Bill> allBills) {
        this.allBills = allBills;
    }

    public void addBill(Bill bill) {
        allBills.add(bill);
    }
    
}

