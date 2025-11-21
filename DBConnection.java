import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/indian_voting_system";
    private static final String USER = "root"; // Replace with your MySQL username
    private static final String PASSWORD = "sachin123"; // Replace with your MySQL password

    public static Connection getConnection() throws SQLException {
        try {
            // Attempt to load the MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, 
                "Database driver not found. Please make sure MySQL connector is in the classpath.", 
                "Database Connection Error", 
                JOptionPane.ERROR_MESSAGE);
            throw new SQLException("Database driver not found", e);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Cannot connect to database. Please check your connection settings.", 
                "Database Connection Error", 
                JOptionPane.ERROR_MESSAGE);
            throw e;
        }
    }
}