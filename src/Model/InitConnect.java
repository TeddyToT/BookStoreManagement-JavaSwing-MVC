/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author TuanMinh
 */
public class InitConnect {    
    public static Connection connectDB() {
        try {
            String dbURL = "jdbc:sqlserver://localhost:1433;"
                    + "databaseName=QuanLyHieuSach;user=sa;password=sa;" + "encrypt=true;trustServerCertificate=true";
            
            Connection conn = DriverManager.getConnection(dbURL);
            if (conn != null) {
                System.out.println("Kết nối database thành công");
                return conn;
            }
            
            return null;
        } catch (SQLException ex) {
            System.out.println("Không thể kết nối database, " + ex);
            return null;
        }	
    }
}
