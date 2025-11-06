/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author TuanMinh
 */
public class CTHD {
    private String maCTHD;
    private String maHD;
    private String maSach;
    private int soLuong;

    public CTHD() {
    }
    
    public String getMaCTHD() {
        return maCTHD;
    }

    public void setMaCTHD(String maCTHD) {
        this.maCTHD = maCTHD;
    }

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    
        public static ArrayList<CTHD> layToanBoCTHD() {
        Connection conn = InitConnect.connectDB();
        ArrayList<CTHD> dscthd = new ArrayList<>();
        
        try {
            String sql = "SELECT MaCTHD, MaHD, MaSach, SoLuong from CHITIETHOADON";
            PreparedStatement pre = conn.prepareStatement(sql);
            ResultSet result = pre.executeQuery();
            
            while (result.next()) {
                CTHD cthd = new CTHD();
                cthd.setMaCTHD(result.getString(1));
                cthd.setMaHD(result.getString(2));
                cthd.setMaSach(result.getString(3));
                cthd.setSoLuong(result.getInt(4));
                dscthd.add(cthd);
            }
        } catch (SQLException ex) {
            System.out.println(ex);
        }
        
        return dscthd;
    }
        
    public static boolean themCTHD(CTHD cthd) {
        Connection conn = InitConnect.connectDB();
        
        try {
            String sql = "INSERT INTO CHITIETHOADON (MaHD, MaSach, SoLuong) VALUES (?, ?, ?)";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, cthd.getMaHD());
            pre.setString(2, cthd.getMaSach());
            pre.setInt(3, cthd.getSoLuong());
            
            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

    public static boolean xoaCTHD(String maHD, String maSach) {
        Connection conn = InitConnect.connectDB();
        
        try {
            String sql = "DELETE FROM CHITIETHOADON WHERE MaHD = ? AND MaSach = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, maHD);
            pre.setString(2, maSach);
            
            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

    public static boolean suaCTHD(String maHD, String maSach, int soLuong) {
        Connection conn = InitConnect.connectDB();
        
        try {
            String sql = "UPDATE CHITIETHOADON SET SoLuong = ? WHERE MaHD = ? AND MaSach = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setInt(1, soLuong);
            pre.setString(2, maHD);
            pre.setString(3, maSach);
            
            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

}
