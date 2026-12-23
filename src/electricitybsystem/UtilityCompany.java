package electricitybsystem;
import java.util.*;
public class UtilityCompany {
    private static UtilityCompany utilityCompanyInstance = null;

    private UtilityCompany() {
        // Private constructor to prevent instantiation
    }

    public static UtilityCompany getInstance() {
        if (utilityCompanyInstance == null) {
            utilityCompanyInstance = new UtilityCompany();
        }
        return utilityCompanyInstance;
    }

    // Update methods and attributes...

    // Example update method
    public void update(String updateInfo) {
        // Logic to update the utility company information
    }
    
}











    

