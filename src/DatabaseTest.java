import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        DatabaseManager manager = new DatabaseManager();

        try {

            int customerId = manager.saveCustomer("Full Databse Test");

            manager.saveOrder("TEST-002", customerId, "A", 2);

            manager.savePayment("TEST-002", 100.00, "SUCCESSFUL");

            manager.saveDelivery("TEST-002", "Vehicle-1", "PENDING");

            System.out.println("All database operations completed!");

        } catch (SQLException e) {
            System.out.println("Test failed!");
            e.printStackTrace();
        }
    }
}
