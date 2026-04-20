package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static Connection conn = null;

    public static Connection getInstance() throws SQLException {

        if (conn == null) {
            String url = "jdbc:mysql://localhost:3306/gestion_paie";
            String user = "root";
            String pass = "";

            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("connexion reussie !");
        }

        return conn;
    }
}
