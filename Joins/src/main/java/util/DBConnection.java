package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
     
	public static Connection getConnection() throws SQLException {
     String URL = "jdbc:mysql://localhost:3306/jdbc";
     String USERNAME = "root";
     String PASSWORD = "4040";
    return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	}
static {
    	try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}
    }
}
