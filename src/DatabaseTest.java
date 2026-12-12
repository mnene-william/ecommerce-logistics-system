import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        DatabaseManager manager = new DatabaseManager();

        try {

            int customerId = manager.saveCustomer("Databse Test Customer");

            manager.saveOrder("TEST-001", customerId, "A", 2);

            System.out.println("Customer and order saved successfuly!");

        } catch (SQLException e) {
            System.out.println("Test failed!");
            e.printStackTrace();
        }
    }
}
