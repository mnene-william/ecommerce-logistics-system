import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseManager {

    public void saveCustomer(String customerName) {

        String sql = "INSERT INTO customers (customer_name) VALUES (?)";

        try (Connection connection = DatabaseConnection.getConnection();

             PreparedStatement statement = connection.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, customerName);

            statement.executeUpdate();

            System.out.println("Customer saved: " + customerName);

            } catch (SQLException e) {

            System.out.println("Failed to save customer.");

            e.printStackTrace();
        }
    }


public void saveOrder(String orderId, int customerId,String productId, int quantity) {

    String sql = "INSERT INTO orders " +

                 "(order_id, customer_id, product_id, quantity, status) " +

                 "VALUES (?, ?, ?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();

         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, orderId);
        statement.setInt(2, customerId);
        statement.setString(3, productId);
        statement.setInt(4, quantity);
        statement.setString(5, "PENDING");

        statement.executeUpdate();

        System.out.println("Order saved: " + orderId);

    } catch (SQLException e) {

        System.out.println("Failed to save order: " + orderId);
        
        e.printStackTrace();
    }
}
}


