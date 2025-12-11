package airline;

import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    
    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/airlinemanagementsystem",
                "root",
                "password"
            );
            s = c.createStatement();
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            System.out.println("Database connection error:");
            e.printStackTrace();
        }
    }
}