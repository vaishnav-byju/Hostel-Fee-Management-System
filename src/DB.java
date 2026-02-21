import java.sql.Connection;
import java.sql.DriverManager;

public class DB {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hostel",
                    "root",
                    "root"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
