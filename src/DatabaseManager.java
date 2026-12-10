import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseManager {

    public void saveCustomer(String customerName) {

        String sql = "INSERT INTO customers (customer_name) VALUES (?)";

        try (Connection connection = DatabaseConnection.getConnection();

             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, customerName);

            statement.executeUpdate();

            System.out.println("Customer saved: " + customerName);

            } catch (SQLException e) {

            System.out.println("Failed to save customer.");
            
            e.printStackTrace();
        }
    }
}

