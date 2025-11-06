/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.*;
import Controller.ThemTaiKhoanController;
import Model.TaiKhoan;
import Model.Sach;
import Model.NhanVien;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author TuanMinh
 */
public class ThemTaiKhoanController {

    private ThemTaiKhoan screen;

    public ThemTaiKhoanController(ThemTaiKhoan screen) {
        this.screen = screen;

        this.screen.printNhanVien(NhanVien.layToanBoNhanVien());

        this.screen.quayLai(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quayLaiBtnActionPerformed(e);
            }
        });

        this.screen.themTaiKhoan(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themTaiKhoanBtnActionPerformed(e);
            }
        });
        
        this.screen.xoaTaiKhoan(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                xoaTaiKhoanBtnActionPerformed(e);
            }
        });

        this.screen.timKiem(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timKiemBtnActionPerformed(e);
            }
        });
    }

    private void timKiemBtnActionPerformed(ActionEvent evt) {
        ArrayList<NhanVien> tatCaNV = NhanVien.layToanBoNhanVien();
        ArrayList<NhanVien> dsCanHienThi = new ArrayList<>();

        for (NhanVien nv : tatCaNV) {
            if (nv.getTenNV().toLowerCase().contains(this.screen.getTenNVField().toLowerCase().trim())
                    && nv.getSoDT().toLowerCase().contains(this.screen.getsoDienThoaiField().toLowerCase().trim())) {
                if (this.screen.getChucVuField() == null) {
                    dsCanHienThi.add(nv);
                } else {
                    if (nv.getChucVu().equalsIgnoreCase(this.screen.getChucVuField())) {
                        dsCanHienThi.add(nv);
                    }
                }
            }
        }

        this.screen.printNhanVien(dsCanHienThi);
    }

    private void quayLaiBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        TrangChu TrangChuScreen = new TrangChu();
        TrangChuController TrangChuController = new TrangChuController(TrangChuScreen);

        TrangChuController.show();
    }

    private void xoaTaiKhoanBtnActionPerformed(ActionEvent evt) {
        if (this.screen.getNhanVienIdSelectedRowOfNhanVienTable() != null) {
            if (TaiKhoan.xoaTaiKhoanQuaMaNV(this.screen.getNhanVienIdSelectedRowOfNhanVienTable())) {
                JOptionPane.showMessageDialog(screen, "Xóa thành công");
                
                this.screen.printNhanVien(NhanVien.layToanBoNhanVien());
            } else {
                JOptionPane.showMessageDialog(screen, "Xóa thất bại");
            }

        } else {
            JOptionPane.showMessageDialog(screen, "Vui lòng chọn nhân viên");
        }
    }

    private void themTaiKhoanBtnActionPerformed(ActionEvent evt) {
        if (this.screen.getNhanVienIdSelectedRowOfNhanVienTable() != null) {
            if (!TaiKhoan.layTTTKQuaMaNV(this.screen.getNhanVienIdSelectedRowOfNhanVienTable()).equals("")) {
                JOptionPane.showMessageDialog(screen, "Nhân viên đã có tài khoản");
                return;
            }

            if (this.screen.getTaiKhoanInput().equals("")) {
                JOptionPane.showMessageDialog(screen, "Vui lòng nhập tài khoản");
                return;
            }

            if (this.screen.getMatKhauInput().equals("")) {
                JOptionPane.showMessageDialog(screen, "Vui lòng nhập mật khẩu");
                return;

            } else {
                if (this.screen.getMatKhauInput().length() < 5) {
                    JOptionPane.showMessageDialog(screen, "Nhập mật khẩu lớn hơn 5 ký tự");
                    return;
                }
            }

            TaiKhoan tk = new TaiKhoan();

            tk.setTaiKhoan(this.screen.getTaiKhoanInput());
            tk.setMatKhau(this.screen.getMatKhauInput());
            tk.setMaNV(this.screen.getNhanVienIdSelectedRowOfNhanVienTable());
            tk.setQuyen(this.screen.getQuyenSelectedRowOfQuyenTable());

            if (TaiKhoan.themTaiKhoan(tk)) {
                JOptionPane.showMessageDialog(screen, "Thêm thành công");

                this.screen.printNhanVien(NhanVien.layToanBoNhanVien());
            } else {
                JOptionPane.showMessageDialog(screen, "Thêm thất bại");
            }
        } else {
            JOptionPane.showMessageDialog(screen, "Vui lòng chọn nhân viên");
        }
    }

    public void show() {
        this.screen.setVisible(true);
    }

}
