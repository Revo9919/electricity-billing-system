package electricitybsystem;
import java.util.*;
import java.util.ArrayList;

public class MeterCollection extends Admin {
      private ArrayList<Meter> meters;

    public MeterCollection(int ID, String email, String password, String fullName, char gender, int phone, int adminSalary) {
        super(ID, email, password, fullName, gender, phone, adminSalary);
        this.meters = new ArrayList<>();
    }

    public void addMeter(Meter meter) {
        meters.add(meter);
    }

    public void removeMeter(Meter meter) {
        meters.remove(meter);
    }

    public void displayMeterInfo(int meterId) {
        // Logic to display meter info
    }

}









 
  