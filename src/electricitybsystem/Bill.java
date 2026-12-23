package electricitybsystem;
import java.util.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Bill class representing an electricity bill
 */
public class Bill {
    private int billID;
    private CalculatorStrategy calculate;
    private String paymentDetails;
    private LocalDateTime date;
    private Meter billMeter;
    private Customer customer;
    private float discount;
    private float extraCharges;
    private float tax;
    private float billAmount;
    
    /**
     * Constructor for Bill class
     * @param billID The bill identifier
     * @param calculate The calculation strategy to use
     * @param paymentDetails Payment details string
     * @param billMeter Meter associated with this bill
     * @param customer Customer who owns the bill
     * @param discount Discount percentage
     * @param extraCharges Additional charges
     * @param tax Tax percentage
     */
    public Bill(int billID, CalculatorStrategy calculate, String paymentDetails, Meter billMeter, Customer customer, float discount, float extraCharges, float tax) {
        this.billID = billID;
        this.calculate = calculate;
        this.paymentDetails = paymentDetails;
        this.date = LocalDateTime.now(); // Set current date and time as the bill's date
        this.billMeter = billMeter;
        this.customer = customer;
        this.discount = discount;
        this.extraCharges = extraCharges;
        this.tax = tax;
        this.billAmount = calculateBill(); // Calculate the initial bill amount
    }

    public int getBillID() {
        return billID;
    }    public CalculatorStrategy getCalculate() {
        return calculate;
    }

    public String getPaymentDetails() {
        return paymentDetails;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public Meter getBillMeter() {
        return billMeter;
    }

    public Customer getCustomer() {
        return customer;
    }

    public float getDiscount() {
        return discount;
    }

    public float getExtraCharges() {
        return extraCharges;
    }

    public float getTax() {
        return tax;
    }

    public float getBillAmount() {
        return billAmount;
    }

    public void setBillID(int billID) {
        this.billID = billID;
    }    public void setCalculate(CalculatorStrategy calculate) {
        this.calculate = calculate;
    }

    public void setPaymentDetails(String paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void setBillMeter(Meter billMeter) {
        this.billMeter = billMeter;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public void setExtraCharges(float extraCharges) {
        this.extraCharges = extraCharges;
    }

    public void setTax(float tax) {
        this.tax = tax;
    }

    public void setBillAmount(float billAmount) {
        this.billAmount = billAmount;
    }
    

    // Operations
    public void displayBillHistory() {
        // This method doesn't make sense in the context of a single Bill and should be in a BillingService class
        // Placeholder implementation
        System.out.println("Bill history: ");
        System.out.println(this.toString());
    }
      public float calculateBill() {
        // Delegates the calculation to the strategy
        return calculate.calculate(
            billMeter.getMeterReading(), 
            billMeter.getMeterRate(), 
            extraCharges, 
            discount, 
            tax
        );
    }
    
    public void viewBill() {
        // Display this bill's details
        System.out.println("Bill ID: " + billID);
        System.out.println("Date: " + date);
        System.out.println("Meter: " + billMeter); // Assuming Meter has a proper toString() method
        System.out.println("Customer: " + customer); // Assuming Customer has a proper toString() method
        System.out.println("Amount: " + billAmount);
    }
    
    // Assume there is a BillingService class to handle the addition of Bills
    public void addBill(Bill bill) {
        // Placeholder
        System.out.println("Adding bill with ID: " + bill.getBillID());
    }
    
    public void payBill() {
        // Placeholder for payment logic
        System.out.println("Paying bill with ID: " + getBillID());
    }
    
    public void addExtraCharges(float charges) {
        this.extraCharges += charges;
        this.billAmount = calculateBill(); // Recalculate the bill amount
    }
    
    public void setCalculator(CalculatorStrategy newStrategy) {
        this.calculate = newStrategy;
        this.billAmount = calculateBill(); // Recalculate the bill amount
    }
    
    // Getters and setters
    // ...

    // Placeholder for setters and getters
    
    @Override
    public String toString() {
        return "Bill{" +
                "billID=" + billID +
                ", paymentDetails='" + paymentDetails + '\'' +
                ", date=" + date +
                ", meter=" + billMeter +
                ", customer=" + customer +
                ", discount=" + discount +
                ", extraCharges=" + extraCharges +
                ", tax=" + tax +
                ", billAmount=" + billAmount +
                '}';
    }


 
    
    
}





