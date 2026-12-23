import dbtest.DB;
import electricitybsystem.*;

/** Run with assertions on: java -ea ... SelfCheck. Set DB_URL to also check login against a test database. */
public class SelfCheck {
    public static void main(String[] args) {
        boolean assertionsOn = false;
        assert assertionsOn = true;
        if (!assertionsOn) {
            throw new IllegalStateException("Run with -ea");
        }

        CalculatorStrategy residential = new ResidentialRateCalculator();
        assert near(residential.calculate(300, 0, 0, 0, 0), 36f);
        assert near(residential.calculate(800, 0, 0, 0, 0), 111f);
        assert near(residential.calculate(900, 0, 0, 0, 0), 129f);
        assert near(residential.calculate(300, 0, 4, 10, 10), 39.6f) : "discount, then tax";

        Customer customer = new Customer(1001, "test@example.com", "secret", "Test User", 'F', 12345);
        Meter meter = new Meter(1, new ActiveMeterState(), "Main St", 1, 1, customer, 300, 0);
        meter.getState().deactivate(meter);
        assert meter.getState().getStateName().equals("Inactive");
        assert near(new Bill(1, residential, "cash", meter, customer, 0, 0, 0).getBillAmount(), 36f);

        Balance balance = customer.getBalance();
        balance.setPaymentMethod(new CreditCardPaymentStrategy());
        assert !balance.chargeBalance(50, "not a card") && balance.getCurrentBalance() == 0;
        assert balance.chargeBalance(50, "4242424242424242,123,12/30,Test User") && balance.getCurrentBalance() == 50;

        String hash = DB.hashPassword("secret");
        assert DB.verifyPassword("secret", hash) && !DB.verifyPassword("wrong", hash);

        if (System.getenv("DB_URL") != null) {
            DB db = DB.getInstance();
            db.addCustomer(customer);
            assert db.authenticateCustomer(1001, "wrong") == null;
            assert db.authenticateCustomer(1001, "secret").getBalance().getCurrentBalance() == 50;
            assert db.authenticateAdmin(1001, "secret") == null : "a customer must not log in as admin";
            assert !db.authenticateUtilityCompany(1001, "secret");
            System.out.println("Database checks passed");
        }
        System.out.println("All checks passed");
    }

    private static boolean near(float actual, float expected) {
        return Math.abs(actual - expected) < 0.01f;
    }
}
