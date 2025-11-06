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
public class TaiKhoan {

    //Tai khoan hien tai
    private static String maNVTKHT = "";
    private static String quyenTKHT = "";

    private String maNV;
    private String taiKhoan;
    private String matKhau;
    private String quyen;

    public TaiKhoan() {
    }

    public static String getMaNVTaiKhoanHienTai() {
        return maNVTKHT;
    }

    public static String getQuyenTaiKhoanHienTai() {
        return quyenTKHT;
    }

    public static void setMaNVTaiKhoanHienTai(String maNV) {
        maNVTKHT = maNV;
    }

    public static void setQuyenTaiKhoanHienTai(String quyen) {
        quyenTKHT = quyen;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getTaiKhoan() {
        return taiKhoan;
    }

    public void setTaiKhoan(String taiKhoan) {
        this.taiKhoan = taiKhoan;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getQuyen() {
        return quyen;
    }

    public void setQuyen(String quyen) {
        this.quyen = quyen;
    }

    public static ArrayList<TaiKhoan> layToanBoTaiKhoan() {
        Connection conn = InitConnect.connectDB();
        ArrayList<TaiKhoan> dstk = new ArrayList<>();

        try {
            String sql = "SELECT TaiKhoan, MaNV, MatKhau, Quyen from TAIKHOAN";
            PreparedStatement pre = conn.prepareStatement(sql);
            ResultSet result = pre.executeQuery();

            while (result.next()) {
                TaiKhoan tk = new TaiKhoan();
                tk.setTaiKhoan(result.getString(1));
                tk.setMaNV(result.getString(2));
                tk.setMatKhau(result.getString(3));
                tk.setQuyen(result.getString(4));
                dstk.add(tk);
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

        return dstk;
    }

    public static String layTTTKQuaMaNV(String TaiKhoan) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "SELECT TaiKhoan from TAIKHOAN WHERE MaNV = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, TaiKhoan);
            ResultSet result = pre.executeQuery();

            TaiKhoan tk = new TaiKhoan();
            boolean flag = false;

            while (result.next()) {
                tk.setTaiKhoan(result.getString(1));

                flag = true;

            }

            if (flag) {
                return tk.getTaiKhoan();
            }
            else{
                return "";
            }
        } catch (SQLException ex) {
            System.out.println(ex);
            
            return "";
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

    public static boolean themTaiKhoan(TaiKhoan tk) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "INSERT INTO TAIKHOAN (TaiKhoan, MaNV, MatKhau, Quyen) VALUES (?, ?, ?, ?)";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, tk.getTaiKhoan());
            pre.setString(2, tk.getMaNV());
            pre.setString(3, tk.getMatKhau());
            pre.setString(4, tk.getQuyen());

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

    public static boolean xoaTaiKhoan(String maTK) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "DELETE FROM TAIKHOAN WHERE TaiKhoan = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, maTK);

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
    
    public static boolean xoaTaiKhoanQuaMaNV(String maNV) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "DELETE FROM TAIKHOAN WHERE MaNV = ?";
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

    public static boolean suaTaiKhoan(String maTK, String maNV, String taiKhoan, String matKhau, String quyen) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "UPDATE TAIKHOAN SET MaNV = ?, TaiKhoan = ?, MatKhau = ?, Quyen = ? WHERE MaTK = ?";
            PreparedStatement pre = conn.prepareStatement(sql);
            pre.setString(1, maNV);
            pre.setString(2, taiKhoan);
            pre.setString(3, matKhau);
            pre.setString(4, quyen);
            pre.setString(7, maTK);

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

    public static boolean kiemTraDangNhap(String taiKhoan, String matKhau) {
        Connection conn = InitConnect.connectDB();

        try {
            String sql = "SELECT TaiKhoan, MatKhau,MaNV, Quyen from TAIKHOAN WHERE TaiKhoan = ? AND MatKhau = ?";
            PreparedStatement pre = conn.prepareStatement(sql);

            pre.setString(1, taiKhoan);
            pre.setString(2, matKhau);
            ResultSet result = pre.executeQuery();

            if (result.next()) {
                maNVTKHT = result.getString(3);
                quyenTKHT = result.getString(4);

                return true;
            } else {
                return false;
            }
        } catch (SQLException ex) {
            System.out.println(ex);
            return false;
        }
    }

}
