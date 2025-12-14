package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnector {

    public static Connection getConnection() throws SQLException {

        String URL = "jdbc:mysql://localhost:3306/instagram_clone";
        String user = "root";
        String pass = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        Connection con = DriverManager.getConnection(URL, user, pass);
        System.out.println("Database connected.");
        return con;  
    }
}
