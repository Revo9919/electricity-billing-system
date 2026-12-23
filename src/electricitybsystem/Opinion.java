package electricitybsystem;
import java.util.*;
public class Opinion {
    private OpinionStrategy opstrategy;
    private String opinion;
    private Customer customer;
    private Meter meter;

    public Opinion(OpinionStrategy opstrategy, String opinion, Customer customer, Meter meter) {
        this.opstrategy = opstrategy;
        this.opinion = opinion;
        this.customer = customer;
        this.meter = meter;
    }

    public void setOpinion(String opinion) {
        this.opinion = opinion;
    }

    // Getters and setters for all fields
    public OpinionStrategy getOpstrategy() {
        return opstrategy;
    }

    public void setOpstrategy(OpinionStrategy opstrategy) {
        this.opstrategy = opstrategy;
    }

    public String getOpinion() {
        return opinion;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Meter getMeter() {
        return meter;
    }

    public void setMeter(Meter meter) {
        this.meter = meter;
    }
}
