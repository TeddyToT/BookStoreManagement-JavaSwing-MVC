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
public class KhachHang {

    private String maKH;
    private String tenKH;
    private String soDT;
    private String diaChi;
    private String ngayDK;

    public KhachHang() {
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getNgayDK() {
        return ngayDK;
    }

    public void setNgayDK(String ngayDK) {
        this.ngayDK = ngayDK;
    }

    public static ArrayList<KhachHang> layToanBoKhachHang() {
        Connection conn = InitConnect.connectDB();
        ArrayList<KhachHang> dskh = new ArrayList<>();

        try {
            String sql = "SELECT MaKH, HoTen, DiaChi, SDT, NgDK from KHACHHANG";
            PreparedStatement pre = conn.prepareStatement(sql);
            ResultSet result = pre.executeQuery();

            while (result.next()) {
                KhachHang kh = new KhachHang();
                kh.setMaKH(result.getString(1));
                kh.setTenKH(result.getString(2));
                kh.setDiaChi(result.getString(3));
                kh.setSoDT(result.getString(4));

                Date date = new Date(result.getDate(5).getTime());
                DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

                kh.setNgayDK(dateFormat.format(date));
                dskh.add(kh);
            }
        } catch (SQLException ex) {
            System.out.println(ex);
        }

        return dskh;
    }

    public static boolean themKhachHang(KhachHang kh) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "INSERT INTO KHACHHANG (HoTen, DiaChi, SDT, NgDK) VALUES (?, ?, ?, ?)";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, kh.getTenKH());
            pre.setString(2, kh.getDiaChi());
            pre.setString(3, kh.getSoDT());

            String ngay[] = kh.getNgayDK().split("/");

            String temp = ngay[0];
            ngay[0] = ngay[1];
            ngay[1] = temp;

            pre.setString(4, String.join("/", ngay));

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

    public static boolean xoaKhachHang(String maKH) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "DELETE FROM KHACHHANG WHERE MaKH = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, maKH);

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

    public static boolean suaKhachHang(KhachHang kh) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "UPDATE KHACHHANG SET HoTen = ?, SDT = ?, DiaChi = ?, NgDK = ? WHERE MaKH = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, kh.getTenKH());
            pre.setString(2, kh.getSoDT());
            pre.setString(3, kh.getDiaChi());

            String ngay[] = kh.getNgayDK().split("/");

            String temp = ngay[0];
            ngay[0] = ngay[1];
            ngay[1] = temp;

            pre.setString(4, String.join("/", ngay));
            pre.setString(5, kh.getMaKH());

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

}
