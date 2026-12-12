import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseManager {
public int saveCustomer(String customerName) throws SQLException {

    String sql = "INSERT INTO customers (customer_name) VALUES (?)";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(
                 sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

        statement.setString(1, customerName);
        statement.executeUpdate();

        try (java.sql.ResultSet result = statement.getGeneratedKeys()) {

            if (result.next()) {
                int customerId = result.getInt(1);

                System.out.println("Customer saved with ID: " + customerId);

                return customerId;
            }
        }
    }

    throw new SQLException("Failed to retrieve generated customer ID.");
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

public void savePayment(String orderId, double amount,
                        String paymentStatus) throws SQLException {

    String sql = "INSERT INTO payments " +
                 "(order_id, amount, payment_status) VALUES (?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, orderId);
        statement.setDouble(2, amount);
        statement.setString(3, paymentStatus);

        statement.executeUpdate();

        System.out.println("Payment saved for order: " + orderId);

    }
}

public void saveDelivery(String orderId, String vehicleId,
                         String deliveryStatus) throws SQLException {

    String sql = "INSERT INTO deliveries " +
                 "(order_id, vehicle_id, delivery_status) " +
                 "VALUES (?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, orderId);
        statement.setString(2, vehicleId);
        statement.setString(3, deliveryStatus);

        statement.executeUpdate();

        System.out.println("Delivery saved for order: " + orderId);

    }
}
}


