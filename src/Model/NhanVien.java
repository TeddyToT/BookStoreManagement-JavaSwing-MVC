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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import java.util.Date;

/**
 *
 * @author TuanMinh
 */
public class NhanVien implements TinhLuong {

    private String maNV;
    private String tenNV;
    private String chucVu;
    private String soDT;
    private String ngayVaoLam;
    private int soNgayLam;
    private double luongCoBan;
    private double luongHangThang;

    public NhanVien(String maNV, String tenNV, String chucVu, String soDT, String ngayVaoLam, int soNgayLam, double luongCoBan, double luongHangThang) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.chucVu = chucVu;
        this.soDT = soDT;
        this.ngayVaoLam = ngayVaoLam;
        this.soNgayLam = soNgayLam;
        this.luongCoBan = luongCoBan;
        this.luongHangThang = luongHangThang;
    }

    public NhanVien() {
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }

    public String getNgayVaoLam() {
        return ngayVaoLam;
    }

    public void setNgayVaoLam(String ngayVaoLam) {
        this.ngayVaoLam = ngayVaoLam;
    }

    public int getSoNgayLam() {
        return soNgayLam;
    }

    public void setSoNgayLam(int soNgayLam) {
        this.soNgayLam = soNgayLam;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public double getLuongHangThang() {
        return luongHangThang;
    }

    public void setLuongHangThang(double luongHangThang) {
        this.luongHangThang = luongHangThang;
    }

    public static ArrayList<NhanVien> layToanBoNhanVien() {
        Connection conn = InitConnect.connectDB();

        ArrayList<NhanVien> dsnv = new ArrayList<>();

        try {
            String sql = "SELECT MaNV, HoTen, TenChucVu, SDT,NgVL , SoNgayLam, LuongCoBan, LuongHangThang, HeSoTN from NHANVIEN";
            PreparedStatement pre = conn.prepareStatement(sql);

            ResultSet result = pre.executeQuery();

            while (result.next()) {
                if (result.getString(3).equals("Kho")) {
                    Kho nv = new Kho();
                    nv.setMaNV(result.getString(1));
                    nv.setTenNV(result.getString(2));
                    nv.setChucVu(result.getString(3));
                    nv.setSoDT(result.getString(4));

                    Date date = new Date(result.getDate(5).getTime());
                    DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

                    nv.setNgayVaoLam(dateFormat.format(date));
                    nv.setSoNgayLam(result.getInt(6));
                    nv.setLuongCoBan(result.getDouble(7));
                    nv.setLuongHangThang(result.getDouble(8));
                    nv.setHeSoTN(result.getDouble(9));

                    dsnv.add(nv);
                } else {
                    NhanVien nv = new BanHang();
                    nv.setMaNV(result.getString(1));
                    nv.setTenNV(result.getString(2));
                    nv.setChucVu(result.getString(3));
                    nv.setSoDT(result.getString(4));

                    Date date = new Date(result.getDate(5).getTime());
                    DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

                    nv.setNgayVaoLam(dateFormat.format(date));
                    nv.setSoNgayLam(result.getInt(6));
                    nv.setLuongCoBan(result.getDouble(7));
                    nv.setLuongHangThang(result.getDouble(8));
                    dsnv.add(nv);
                }

            }
        } catch (SQLException ex) {

        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex);
            }
        }
        return dsnv;
    }

    public static boolean themNhanVien(NhanVien nv) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "INSERT INTO NHANVIEN (HoTen,TenChucVu, SDT,NgVL, SoNgayLam,HeSoTN,LuongCoBan, LuongHangThang) VALUES (?, ?, ?, ?, ?,?,?,?)";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, nv.getTenNV());
            pre.setString(2, nv.getChucVu());
            pre.setString(3, nv.getSoDT());

            String ngay[] = nv.getNgayVaoLam().split("/");

            String temp = ngay[0];
            ngay[0] = ngay[1];
            ngay[1] = temp;

            pre.setString(4, String.join("/", ngay));

            pre.setInt(5, nv.getSoNgayLam());

            if (nv.getChucVu().equals("Kho")) {
                Kho newNV = (Kho) nv;

                pre.setDouble(6, newNV.getHeSoTN());
            } else {
                pre.setDouble(6, 0);
            }

            pre.setDouble(7, nv.getLuongCoBan());
            pre.setDouble(8, nv.getLuongHangThang());

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

    public static boolean xoaNhanVien(String maNV) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "DELETE FROM NHANVIEN WHERE MaNV = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, maNV);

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


    public static boolean suaMotNhanVien(NhanVien nv) {
        Connection conn = InitConnect.connectDB();

        try {
            nv.tinhLuong();

            if (nv.getChucVu().equals("Kho")) {
                String sql = "UPDATE NHANVIEN SET HoTen = ?, SDT = ?, TenChucVu =?, NgVL = ?,SoNgayLam = ?, LuongCoBan = ?, LuongHangThang = ?, HeSoTN = ? WHERE MaNV = ?";
                PreparedStatement pre = conn.prepareStatement(sql);

                Kho newNV = (Model.Kho) nv;

                pre.setString(1, nv.getTenNV());
                pre.setString(2, nv.getSoDT());
                pre.setString(3, nv.getChucVu());

                String ngay[] = nv.getNgayVaoLam().split("/");

                String temp = ngay[0];
                ngay[0] = ngay[1];
                ngay[1] = temp;

                pre.setString(4, String.join("/", ngay));
                pre.setInt(5, nv.getSoNgayLam());
                pre.setDouble(6, nv.getLuongCoBan());
                pre.setDouble(7, nv.getLuongHangThang());
                pre.setDouble(8, newNV.getHeSoTN());
                pre.setString(9, nv.getMaNV());

                pre.executeUpdate();
                int rowsAffected = pre.executeUpdate();
                return rowsAffected > 0;
            } else {
                String sql = "UPDATE NHANVIEN SET HoTen = ?, SDT = ?, TenChucVu =?, NgVL = ?,SoNgayLam = ?, LuongCoBan = ?, LuongHangThang = ?, HeSoTN = ? WHERE MaNV = ?";
                PreparedStatement pre = conn.prepareStatement(sql);

                pre.setString(1, nv.getTenNV());
                pre.setString(2, nv.getSoDT());
                pre.setString(3, nv.getChucVu());

                String ngay[] = nv.getNgayVaoLam().split("/");

                String temp = ngay[0];
                ngay[0] = ngay[1];
                ngay[1] = temp;

                pre.setString(4, String.join("/", ngay));
                pre.setInt(5, nv.getSoNgayLam());
                pre.setDouble(6, nv.getLuongCoBan());
                pre.setDouble(7, nv.getLuongHangThang());
                pre.setDouble(8, 0);
                pre.setString(9, nv.getMaNV());

                pre.executeUpdate();
                int rowsAffected = pre.executeUpdate();
                return rowsAffected > 0;
            }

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

    @Override
    public void tinhLuong() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
