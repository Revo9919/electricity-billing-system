package electricitybsystem;
//package electricitybsystem;
import java.util.*;
import java.util.ArrayList;

public class Admin extends User {
        private int adminSalary;
    private ArrayList<Customer> customers;
    public Admin(int ID, String email, String password, String fullName, char gender, int phone, int adminSalary) {
        super(ID, email, password, fullName, gender, phone);
        this.adminSalary = adminSalary;
        this.customers = new ArrayList<>();
    }

    public void setAdminSalary(int adminSalary) {
        this.adminSalary = adminSalary;
    }

    public void setCustomers(ArrayList<Customer> customers) {
        this.customers = customers;
    }

    public int getAdminSalary() {
        return adminSalary;
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    // Admin-specific methods
    public void manageCustomerInfo() {
        // Logic to manage customer info
    }

    public boolean checkFeedback(String feedback) {
        // Logic to check feedback
        return false; // Placeholder return value
    }
    
    
    
    
    
}






