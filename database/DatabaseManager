package database;
import java.sql.*;

public class DatabaseManager {
    public static void connect() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:sqlite:students.db");
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS students (id TEXT PRIMARY KEY, name TEXT, dept TEXT)");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}