import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    // These will have to be updated according to your DB setup for it to run
    private static final String URL = "Replace appropiately with your database URL";
    private static final String USER = "Replace appropiately with your database username";
    private static final String PASSWORD = "Replace appropiately with your database password";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
