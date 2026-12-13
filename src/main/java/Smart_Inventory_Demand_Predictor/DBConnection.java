
package Smart_Inventory_Demand_Predictor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/smart_inventory";

    private static final String USER = "Muskan";
    private static final String PASSWORD = "Muskan@1234";

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
