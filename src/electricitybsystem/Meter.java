package electricitybsystem;
import java.util.*;
public class Meter 
{
    private int meterID;
    private MeterState state;
    private String streetName;
    private int buildingNum;
    private int apartNum;
    private Customer owner; // Assuming Customer is a class defined elsewhere
    private float meterReading;
    private float meterRate;

    public Meter(int meterID, MeterState state, String streetName, int buildingNum, int apartNum, Customer owner, float meterReading, float meterRate) {
        this.meterID = meterID;
        this.state = state;
        this.streetName = streetName;
        this.buildingNum = buildingNum;
        this.apartNum = apartNum;
        this.owner = owner;
        this.meterReading = meterReading;
        this.meterRate = meterRate;
    }

    public void setMeterID(int meterID) {
        this.meterID = meterID;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public void setBuildingNum(int buildingNum) {
        this.buildingNum = buildingNum;
    }

    public void setApartNum(int apartNum) {
        this.apartNum = apartNum;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }

    public void setMeterReading(float meterReading) {
        this.meterReading = meterReading;
    }

    public void setMeterRate(float meterRate) {
        this.meterRate = meterRate;
    }

    public int getMeterID() {
        return meterID;
    }

    public MeterState getState() {
        return state;
    }

    public String getStreetName() {
        return streetName;
    }

    public int getBuildingNum() {
        return buildingNum;
    }

    public int getApartNum() {
        return apartNum;
    }

    public Customer getOwner() {
        return owner;
    }

    public float getMeterReading() {
        return meterReading;
    }

    public float getMeterRate() {
        return meterRate;
    }

    

    public void setState(MeterState state) {
        this.state = state;
    }

    public void printStatus() {
        // Logic to print the status of the meter
    }

    public void updateReading(float newReading) {
        this.meterReading = newReading;
        // Additional logic for updating the reading
    }

    public void displayMeterInfo() {
        // Logic to display meter info
    }

    public void enterMeterReading(float reading) {
        // Logic to enter a new meter reading
    }

    public void displayMeterReading() {
        // Logic to display the meter reading
    }

    public void updateElectricMeterRate(float newRate) {
        this.meterRate = newRate;
        // Additional logic for updating the rate
    }
}





 


