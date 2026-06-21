import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    private static final String URL =
        "jdbc:mysql://localhost:3306/java_crud";

    private static final String USER = "root";

    private static final String PASSWORD = "12345";

    public static Connection connect() {

        try {

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return null;

        }

    }

}