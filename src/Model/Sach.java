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
public class Sach {

    private String maSach;
    private String tenSach;
    private String tacGia;
    private String tenNXB;
    private String theLoai;
    private int namXB;
    private double donGia;
    private int tonKho;

    public Sach() {
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public String getTenNXB() {
        return tenNXB;
    }

    public void setTenNXB(String tenNXB) {
        this.tenNXB = tenNXB;
    }

    public int getNamXB() {
        return namXB;
    }

    public void setNamXB(int namXB) {
        this.namXB = namXB;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getTonKho() {
        return tonKho;
    }

    public void setTonKho(int tonKho) {
        this.tonKho = tonKho;
    }

    public static ArrayList<Sach> layToanBoSach() {
        Connection conn = InitConnect.connectDB();
        ArrayList<Sach> dssach = new ArrayList<>();

        try {
            String sql = "SELECT MaSach, TenSach, TenTacGia, TenNXB, TenTheLoai, NamXuatBan, DonGiaBan, TonKho from SACH";
            PreparedStatement pre = conn.prepareStatement(sql);
            ResultSet result = pre.executeQuery();

            while (result.next()) {
                Sach sach = new Sach();
                sach.setMaSach(result.getString(1));
                sach.setTenSach(result.getString(2));
                sach.setTacGia(result.getString(3));
                sach.setTenNXB(result.getString(4));
                sach.setTheLoai(result.getString(5));
                sach.setNamXB(result.getInt(6));
                sach.setDonGia(result.getDouble(7));
                sach.setTonKho(result.getInt(8));
                dssach.add(sach);
            }
        } catch (SQLException ex) {
            System.out.println(ex);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex);
            }
        }

        return dssach;
    }

    public static Sach layTenSachQuaMaSach(String maSach) {
        Connection conn = InitConnect.connectDB();
        try {
            String sql = "SELECT TenSach, TenTacGia, TenNXB, TenTheLoai, NamXuatBan, DonGiaBan, TonKho from SACH WHERE MaSach = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, maSach);
            ResultSet result = pre.executeQuery();

            boolean flag = false;

            Sach sach = new Sach();
            while (result.next()) {
                sach.setTenSach(result.getString(1));
                sach.setTacGia(result.getString(2));
                sach.setTenNXB(result.getString(3));
                sach.setTheLoai(result.getString(4));
                sach.setNamXB(result.getInt(5));
                sach.setDonGia(result.getDouble(6));
                sach.setTonKho(result.getInt(7));

                flag = true;
            }

            if (flag) {
                return sach;
            }
            else{
                return null;
            }
        } catch (SQLException ex) {
            System.out.println(ex);
            
            return null;
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex);
            }
        }
    }

    public static boolean themSach(Sach sach) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "INSERT INTO SACH (TenSach, TenTacGia, TenNXB, TenTheLoai, NamXuatBan, DonGiaBan, TonKho) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, sach.getTenSach());
            pre.setString(2, sach.getTacGia());
            pre.setString(3, sach.getTenNXB());
            pre.setString(4, sach.getTheLoai());
            pre.setInt(5, sach.getNamXB());
            pre.setDouble(6, sach.getDonGia());
            pre.setInt(7, sach.getTonKho());

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex);
            }
        }
    }

    public static boolean xoaSach(String maSach) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "DELETE FROM SACH WHERE MaSach = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, maSach);

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex);
            }
        }
    }

    public static boolean suaSach(Sach s) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "UPDATE SACH SET TenSach = ?, TenTacGia = ?, TenNXB = ?, TenTheLoai = ?, NamXuatBan = ?, DonGiaBan = ?, TonKho = ? WHERE MaSach = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, s.getTenSach());
            pre.setString(2, s.getTacGia());
            pre.setString(3, s.getTenNXB());
            pre.setString(4, s.getTheLoai());
            pre.setInt(5, s.getNamXB());
            pre.setDouble(6, s.getDonGia());
            pre.setInt(7, s.getTonKho());
            pre.setString(8, s.getMaSach());

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex);
            }
        }
    }

}
