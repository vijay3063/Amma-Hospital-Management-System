import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        // DATABASE URL
        String url = "jdbc:mysql://localhost:3306/hospital";
        String username = "root";
        String password = "Sum@n7852";

        // Establish the connection
        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            System.out.println("Connected to the Database");
            System.out.println(connection);
        }
        catch (SQLException e) {
            System.out.println("Connection Failed: " + e.getMessage());
        }
    }
}