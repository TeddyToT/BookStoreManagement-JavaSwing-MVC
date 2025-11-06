/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author TuanMinh
 */
public class HoaDon {

    private String maHD;
    private String maNV;
    private String maKH;
    private double triGia;
    private String ngayLapHD;

    public HoaDon() {
    }

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public double getTriGia() {
        return triGia;
    }

    public void setTriGia(double triGia) {
        this.triGia = triGia;
    }

    public String getNgayLapHD() {
        return ngayLapHD;
    }

    public void setNgayLapHD(String ngayLapHD) {
        this.ngayLapHD = ngayLapHD;
    }

    public static ArrayList<HoaDon> layToanBoHoaDon() {
        Connection conn = InitConnect.connectDB();
        ArrayList<HoaDon> dshd = new ArrayList<>();

        try {
            String sql = "SELECT MaHD, MaNV, MaKH, TriGia, NgLapHD from HOADON";
            PreparedStatement pre = conn.prepareStatement(sql);
            ResultSet result = pre.executeQuery();

            while (result.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHD(result.getString(1));
                hd.setMaNV(result.getString(2));
                hd.setMaKH(result.getString(3));
                hd.setTriGia(result.getDouble(4));

                Date date = new Date(result.getDate(5).getTime());
                DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

                hd.setNgayLapHD(dateFormat.format(date));
                dshd.add(hd);
            }
        } catch (SQLException ex) {
            System.out.println(ex);
        }

        return dshd;
    }

    public static String themHoaDon(HoaDon hd) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "INSERT INTO HOADON (MaNV, MaKH, TriGia, NgLapHD) VALUES (?, ?, ?, ?)";
            PreparedStatement pre = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            pre.setString(1, hd.getMaNV());
            pre.setString(2, hd.getMaKH());
            pre.setDouble(3, hd.getTriGia());

            String ngay[] = hd.getNgayLapHD().split("/");

            String temp = ngay[0];
            ngay[0] = ngay[1];
            ngay[1] = temp;

            pre.setString(4, String.join("/", ngay));

            pre.executeUpdate();

            ResultSet generatedKeysResultSet = pre.getGeneratedKeys();

            generatedKeysResultSet.next();
            long id = generatedKeysResultSet.getLong(1);

            String newHDId = String.valueOf(id);

            return newHDId;
        } catch (SQLException ex) {
            System.out.println(ex);
            return "";
        }
    }

    public static boolean xoaHoaDon(String maHD) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "DELETE FROM CHITIETHOADON WHERE MaHD = ?";
            PreparedStatement pre1 = conn.prepareStatement(sql);
            pre1.setString(1, maHD);

            sql = "DELETE FROM HOADON WHERE MaHD = ?";
            PreparedStatement pre2 = conn.prepareStatement(sql);
            pre2.setString(1, maHD);

            int rowsAffected1 = pre1.executeUpdate();
            int rowsAffected2 = pre2.executeUpdate();
            
            return rowsAffected2 > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

    public static boolean suaHoaDon(HoaDon hd) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "UPDATE HOADON SET MaNV = ?, MaKH = ?, TriGia = ?, NgLapHD = ? WHERE MaHD = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, hd.getMaNV());
            pre.setString(2, hd.getMaKH());
            pre.setDouble(3, hd.getTriGia());

            String ngay[] = hd.getNgayLapHD().split("/");

            String temp = ngay[0];
            ngay[0] = ngay[1];
            ngay[1] = temp;

            pre.setString(4, String.join("/", ngay));
            pre.setString(5, hd.getMaHD());

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

}
