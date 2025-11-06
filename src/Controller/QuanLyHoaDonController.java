/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.*;
import Controller.QuanLyHoaDonController;
import Model.NhanVien;
import Model.HoaDon;
import Model.CTHD;
import Model.KhachHang;
import Model.TaiKhoan;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JOptionPane;

/**
 *
 * @author TuanMinh
 */
public class QuanLyHoaDonController {

    private QuanLyHoaDon screen;

    public QuanLyHoaDonController(QuanLyHoaDon screen) {
        this.screen = screen;

        this.screen.printHoaDon(layDanhSachHoaDonDaChuyenDoi(HoaDon.layToanBoHoaDon()));

        this.screen.quayLai(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quayLaiBtnActionPerformed(e);
            }
        });

        this.screen.refresh(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshBtnActionPerformed(e);
            }
        });

        this.screen.themHoaDon(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themHoaDonBtnActionPerformed(e);
            }
        });

        this.screen.timKiem(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timKiemBtnActionPerformed(e);
            }
        });

        this.screen.xoaHoaDon(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                xoaBtnActionPerformed(e);
            }
        });
    }

    public ArrayList<HoaDon> layDanhSachHoaDonDaChuyenDoi(ArrayList<HoaDon> hoaDon) {
        ArrayList<NhanVien> tatCaNhanVien = NhanVien.layToanBoNhanVien();
        ArrayList<KhachHang> tatCaKhachHang = KhachHang.layToanBoKhachHang();

        for (NhanVien nv : tatCaNhanVien) {
            for (HoaDon hd : hoaDon) {
                if (hd.getMaNV().equals(nv.getMaNV())) {

                    hd.setMaNV(nv.getTenNV());
                }
            }
        }

        for (KhachHang kh : tatCaKhachHang) {
            for (HoaDon hd : hoaDon) {
                if (hd.getMaKH().equals(kh.getMaKH())) {
                    hd.setMaKH(kh.getTenKH());
                }
            }
        }

        return hoaDon;
    }

    private void quayLaiBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        TrangChu trangChuScreen = new TrangChu();
        TrangChuController trangChuController = new TrangChuController(trangChuScreen);

        trangChuController.show();
    }

    private void xoaBtnActionPerformed(ActionEvent evt) {
        if (this.screen.getHoaDonIdSelectedRowOfTableHoaDon() != null) {
            int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn xóa", "Xác nhận xóa",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (res == JOptionPane.YES_OPTION) {
                if (HoaDon.xoaHoaDon(this.screen.getHoaDonIdSelectedRowOfTableHoaDon())) {
                    this.screen.printHoaDon(layDanhSachHoaDonDaChuyenDoi(HoaDon.layToanBoHoaDon()));

                    this.screen.clearCTHDTable();
                    JOptionPane.showMessageDialog(screen, "Xóa thành công");
                } else {
                    JOptionPane.showMessageDialog(screen, "Xóa thất bại");
                }
            }

        } else {
            JOptionPane.showMessageDialog(screen, "Vui lòng chọn hóa đơn");
        }
    }

    private void refreshBtnActionPerformed(ActionEvent evt) {
        this.screen.resetSearchBlank();
        this.screen.printHoaDon(layDanhSachHoaDonDaChuyenDoi(HoaDon.layToanBoHoaDon()));

        this.screen.clearCTHDTable();
    }

    private void timKiemBtnActionPerformed(ActionEvent evt) {
        ArrayList<HoaDon> tatCaHoaDon = layDanhSachHoaDonDaChuyenDoi(HoaDon.layToanBoHoaDon());
        ArrayList<HoaDon> dsCanHienThi = new ArrayList<>();

        for (HoaDon hd : tatCaHoaDon) {
            if (hd.getMaKH().toLowerCase().contains(this.screen.getTenKhachHangField().toLowerCase().trim())
                    && hd.getMaNV().toLowerCase().contains(this.screen.getTenNhanVienField().toLowerCase().trim())) {
                dsCanHienThi.add(hd);
            }
        }

        this.screen.printHoaDon(layDanhSachHoaDonDaChuyenDoi(dsCanHienThi));
    }

    private void themHoaDonBtnActionPerformed(ActionEvent evt) {
        if (TaiKhoan.getQuyenTaiKhoanHienTai().equals("BanHang")) {
            screen.setVisible(false);

            TaoHoaDon themHoaDonScreen = new TaoHoaDon();
            ThemHoaDonController themHoaDonController = new ThemHoaDonController(themHoaDonScreen);

            themHoaDonController.show();
        } else {
            JOptionPane.showMessageDialog(screen, "Bạn không có quyền này");
        }
    }

    public void show() {
        this.screen.setVisible(true);
    }

}
