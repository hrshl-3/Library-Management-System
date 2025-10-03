import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    //Database credentials
    private static final String url = "jdbc:mysql://localhost:3306/LibraryDB"; 
    private static final String username = "YOUR_MYSQL_USERNAME"; // <--CHANGE THIS
    private static final String password = "YOUR_MYSQL_PASSWORD"; // <--CHANGE THIS

    //Method to be called for establishing connection before any query
    public static Connection gConnection() {
        try {
            //Creating connection
            Connection conn = DriverManager.getConnection(url, username, password);
            return conn;
        } catch (SQLException e) {
            System.out.println(ConsoleColors.red+"(CONNECTION FAILED!)"+ConsoleColors.reset);
            e.printStackTrace();
            return null;
        }
    }
}
