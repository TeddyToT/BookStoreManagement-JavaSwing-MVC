/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Model.TaiKhoan;

import view.*;
import Controller.TrangChuController;
import Model.NhanVien;
import javax.swing.JOptionPane;

/**
 *
 * @author TuanMinh
 */
public class TrangChuController {

    private TrangChu screen;

    public TrangChuController(TrangChu screen) {
        this.screen = screen;

        this.screen.dangXuat(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dangXuatBtnActionPerformed(e);
            }
        });

        this.screen.onClickQLKhachHang(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                QLKHBtnActionPerformed(e);
            }
        });

        this.screen.onClickQLNhanVien(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                QLNVBtnActionPerformed(e);
            }
        });

        this.screen.onClickQLHoaDon(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                QLHDBtnActionPerformed(e);
            }
        });

        this.screen.onClickQLSach(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                QLSBtnActionPerformed(e);
            }
        });

        this.screen.onClickQLTaiKhoan(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                QLTKBtnActionPerformed(e);
            }
        });
    }

    private void dangXuatBtnActionPerformed(java.awt.event.ActionEvent evt) {
        TaiKhoan.setMaNVTaiKhoanHienTai("");
        TaiKhoan.setQuyenTaiKhoanHienTai("");

        screen.setVisible(false);

        DangNhap dangNhapScreen = new DangNhap();
        DangNhapController dangNhapController = new DangNhapController(dangNhapScreen);

        dangNhapController.show();
    }

    private void QLKHBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (!TaiKhoan.getQuyenTaiKhoanHienTai().equals("Kho")) {
            screen.setVisible(false);

            QuanLyKhachHang quanLyKhachHangScreen = new QuanLyKhachHang();
            QuanLyKhachHangController quanLyKhachHangController = new QuanLyKhachHangController(quanLyKhachHangScreen);

            quanLyKhachHangController.show();
        } else {
            JOptionPane.showMessageDialog(screen, "Bạn không có quyền này");
        }
    }

    private void QLNVBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (TaiKhoan.getQuyenTaiKhoanHienTai().equals("Admin")) {
            screen.setVisible(false);

            QuanLyNhanVien quanLyNhanVienScreen = new QuanLyNhanVien();
            QuanLyNhanVienController quanLyNhanVienController = new QuanLyNhanVienController(quanLyNhanVienScreen);

            quanLyNhanVienController.show();
        } else {
            JOptionPane.showMessageDialog(screen, "Bạn không có quyền này");
        }
    }

    private void QLHDBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (!TaiKhoan.getQuyenTaiKhoanHienTai().equals("Kho")) {
            screen.setVisible(false);

            QuanLyHoaDon quanLyHoaDonScreen = new QuanLyHoaDon();
            QuanLyHoaDonController quanLyHoaDonController = new QuanLyHoaDonController(quanLyHoaDonScreen);

            quanLyHoaDonController.show();
        } else {
            JOptionPane.showMessageDialog(screen, "Bạn không có quyền này");
        }
    }

    private void QLSBtnActionPerformed(java.awt.event.ActionEvent evt) {
        screen.setVisible(false);

        QuanLySach quanLySachScreen = new QuanLySach();
        QuanLySachController quanLySachController = new QuanLySachController(quanLySachScreen);

        quanLySachController.show();
    }

    private void QLTKBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (TaiKhoan.getQuyenTaiKhoanHienTai().equals("Admin")) {
            screen.setVisible(false);

            ThemTaiKhoan quanLyTaiKhoanScreen = new ThemTaiKhoan();
            ThemTaiKhoanController ThemTaiKhoanController = new ThemTaiKhoanController(quanLyTaiKhoanScreen);

            ThemTaiKhoanController.show();
        } else {
            JOptionPane.showMessageDialog(screen, "Bạn không có quyền này");
        }
    }

    public void show() {
        this.screen.setVisible(true);
    }

}
