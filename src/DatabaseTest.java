import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        DatabaseManager manager = new DatabaseManager();

        try {

            int customerId = manager.saveCustomer("Databse Test Customer");

            System.out.println("Retrieved customer ID: " + customerId);

        } catch (SQLException e) {
            System.out.println("Customer test failed!");
            e.printStackTrace();
        }
    }
}
