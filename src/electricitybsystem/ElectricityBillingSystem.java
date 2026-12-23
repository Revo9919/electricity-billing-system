package electricitybsystem;

import Boundary.Login;

/** Entry point: opens the login window. */
public class ElectricityBillingSystem {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
    }
}
