package dbtest;

import electricitybsystem.Admin;
import electricitybsystem.Customer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Singleton database access. Tables are defined in database/schema.sql.
 * Connection settings come from DB_URL, DB_USER and DB_PASSWORD.
 */
public class DB {
    private static final int ITERATIONS = 210_000;
    private static final int KEY_BITS = 256;

    private static DB instance;

    private final Connection con;

    private DB() {
        String url = env("DB_URL", "jdbc:mysql://localhost:3306/electricitydb?serverTimezone=UTC");
        try {
            con = DriverManager.getConnection(url, env("DB_USER", "root"), env("DB_PASSWORD", ""));
        } catch (SQLException e) {
            throw new IllegalStateException("Could not connect to the database: " + e.getMessage(), e);
        }
    }

    public static synchronized DB getInstance() {
        if (instance == null) {
            instance = new DB();
        }
        return instance;
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null ? fallback : value;
    }

    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO customer (ID, Balance, email, password, fullName, gender, phone) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, customer.getID());
            stmt.setFloat(2, customer.getBalance().getCurrentBalance());
            stmt.setString(3, customer.getEmail());
            stmt.setString(4, hashPassword(customer.getPassword()));
            stmt.setString(5, customer.getFullName());
            stmt.setString(6, String.valueOf(customer.getGender()));
            stmt.setInt(7, customer.getPhone());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not add the customer: " + e.getMessage(), e);
        }
    }

    /** Returns the customer, or null when the ID or password is wrong. */
    public Customer authenticateCustomer(int id, String password) {
        return find("SELECT * FROM customer WHERE ID = ?", id, password, rs -> {
            Customer customer = new Customer(rs.getInt("ID"), rs.getString("email"), null,
                    rs.getString("fullName"), rs.getString("gender").charAt(0), rs.getInt("phone"));
            customer.getBalance().setCurrentBalance(rs.getFloat("Balance"));
            return customer;
        });
    }

    /** Returns the admin, or null when the ID or password is wrong. */
    public Admin authenticateAdmin(int id, String password) {
        return find("SELECT * FROM admin WHERE ID = ?", id, password, rs ->
                new Admin(rs.getInt("ID"), rs.getString("email"), null, rs.getString("fullName"),
                        rs.getString("gender").charAt(0), rs.getInt("phone"), rs.getInt("AdminSalary")));
    }

    public boolean authenticateUtilityCompany(int id, String password) {
        return find("SELECT * FROM utilitycompany WHERE UtilityCompanyID = ?", id, password, rs -> true) != null;
    }

    private interface RowMapper<T> {
        T map(ResultSet rs) throws SQLException;
    }

    private <T> T find(String sql, int id, String password, RowMapper<T> mapper) {
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && verifyPassword(password, rs.getString("password")) ? mapper.map(rs) : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not log in: " + e.getMessage(), e);
        }
    }

    /** Salted PBKDF2, stored as "salt:hash" in Base64. */
    public static String hashPassword(String password) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        Base64.Encoder encoder = Base64.getEncoder();
        return encoder.encodeToString(salt) + ":" + encoder.encodeToString(pbkdf2(password, salt));
    }

    public static boolean verifyPassword(String password, String stored) {
        String[] parts = stored.split(":");
        if (parts.length != 2) {
            return false;
        }
        Base64.Decoder decoder = Base64.getDecoder();
        return MessageDigest.isEqual(decoder.decode(parts[1]), pbkdf2(password, decoder.decode(parts[0])));
    }

    private static byte[] pbkdf2(String password, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_BITS);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Could not hash the password", e);
        }
    }

    /** Prints a hash to paste into the admin or utilitycompany table: java dbtest.DB "the password" */
    public static void main(String[] args) {
        System.out.println(hashPassword(args[0]));
    }
}
