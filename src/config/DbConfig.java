package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConfig {
    private static final String URL="jdbc:mysql://localhost:3306/garage";

    private static final String USER="root";

    private static final String PASS="abhi@196";
            
    public static Connection getConnection() throws SQLException
    {
        Connection conn = DriverManager.getConnection(URL, USER, PASS);
        return conn;
    }

}
