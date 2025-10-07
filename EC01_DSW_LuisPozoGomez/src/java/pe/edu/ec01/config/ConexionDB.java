package pe.edu.ec01.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDB {
    private static Connection conn = null;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/dbbicicleta?useSSL=false&serverTimezone=UTC",
                    "root", "123456"  // 
                );
                System.out.println("✅ Conexión exitosa a MySQL.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
