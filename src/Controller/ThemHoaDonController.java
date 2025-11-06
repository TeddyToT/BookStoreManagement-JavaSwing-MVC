/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.*;
import Controller.ThemHoaDonController;
import Model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author TuanMinh
 */
public class ThemHoaDonController {

    private TaoHoaDon screen;

    public ThemHoaDonController(TaoHoaDon screen) {
        this.screen = screen;

        this.screen.printSach(Sach.layToanBoSach());
        this.screen.printKhachHang(KhachHang.layToanBoKhachHang());

        this.screen.quayLai(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quayLaiBtnActionPerformed(e);
            }
        });

        this.screen.timKiemKhachHang(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timKiemKhachHangBtnActionPerformed(e);
            }
        });

        this.screen.timKiemSach(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timKiemSachBtnActionPerformed(e);
            }
        });

        this.screen.themSachVaoGio(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themSachBtnActionPerformed(e);
            }
        });

        this.screen.themHoaDon(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themHoaDonBtnActionPerformed(e);
            }
        });
    }

    private void themSachBtnActionPerformed(ActionEvent evt) {
        if (this.screen.getSachIdSelectedRowOfSachTable() != null) {
            if (this.screen.getSoLuongSachInput() <= 0) {
                JOptionPane.showMessageDialog(screen, "Vui lòng chọn số lượng sách");
                return;
            }

            ArrayList<CTHD> dscthd = this.screen.getCTHDTableList();

            for (CTHD cthd : dscthd) {
                if (cthd.getMaSach().equals(this.screen.getSachIdSelectedRowOfSachTable())) {
                    cthd.setSoLuong(cthd.getSoLuong() + this.screen.getSoLuongSachInput());

                    this.screen.printCTHD(dscthd);

                    this.screen.tinhTongTien();
                    this.screen.clearSoLuong();
                    return;
                }
            }

            CTHD newSanPham = new CTHD();

            newSanPham.setMaSach(this.screen.getSachIdSelectedRowOfSachTable());
            newSanPham.setSoLuong(this.screen.getSoLuongSachInput());
            dscthd.add(newSanPham);

            this.screen.setCTHDTableList(dscthd);

            this.screen.printCTHD(dscthd);

            this.screen.tinhTongTien();
            this.screen.clearSoLuong();
        } else {
            JOptionPane.showMessageDialog(screen, "Vui lòng chọn sách");
        }
    }

    private void themHoaDonBtnActionPerformed(ActionEvent evt) {
        if (this.screen.getKhachHangIdSelectedRowOfKhachHangTable() == null) {
            JOptionPane.showMessageDialog(screen, "Bạn chưa chọn khách hàng");
            return;
        }

        if (this.screen.getCTHDTableList().isEmpty()) {
            JOptionPane.showMessageDialog(screen, "Bạn chưa chọn sản phẩm");
            return;
        }

        HoaDon hd = new HoaDon();

        if (TaiKhoan.getMaNVTaiKhoanHienTai() == null) {
            hd.setMaNV("");

        } else {
            hd.setMaNV(TaiKhoan.getMaNVTaiKhoanHienTai());
        }

        hd.setMaKH(this.screen.getKhachHangIdSelectedRowOfKhachHangTable());
        hd.setTriGia(Double.parseDouble(this.screen.getTriGia()));

        String currentDate = LocalDate.now().toString();

        String ngay[] = currentDate.split("-");

        String temp = ngay[0];
        ngay[0] = ngay[2];
        ngay[2] = temp;

        hd.setNgayLapHD(String.join("/", ngay));

        String hdId = HoaDon.themHoaDon(hd);

        if (!hdId.equals("")) {
            ArrayList<CTHD> dscthd = this.screen.getCTHDTableList();

            for (CTHD cthd : dscthd) {
                CTHD ct = new CTHD();

                ct.setMaHD(hdId);
                ct.setMaSach(cthd.getMaSach());
                ct.setSoLuong(cthd.getSoLuong());

                if (!CTHD.themCTHD(ct)) {
                    JOptionPane.showMessageDialog(screen, "Thêm thất bại");
                    return;
                }
            }

            JOptionPane.showMessageDialog(screen, "Thêm thành công");

            screen.setVisible(false);

            QuanLyHoaDon QuanLyHoaDonScreen = new QuanLyHoaDon();
            QuanLyHoaDonController QuanLyHoaDonController = new QuanLyHoaDonController(QuanLyHoaDonScreen);

            QuanLyHoaDonController.show();
        } else {
            JOptionPane.showMessageDialog(screen, "Thêm thất bại");
        }
    }

    private void timKiemSachBtnActionPerformed(ActionEvent evt) {
        ArrayList<Sach> tatCaSach = Sach.layToanBoSach();
        ArrayList<Sach> dsCanHienThi = new ArrayList<>();

        for (Sach s : tatCaSach) {
            if (s.getTenSach().toLowerCase().contains(this.screen.getTenSachInput().toLowerCase().trim())
                    && s.getTheLoai().toLowerCase().contains(this.screen.getTheLoaiInput().toLowerCase().trim())) {
                dsCanHienThi.add(s);
            }
        }

        this.screen.printSach(dsCanHienThi);
    }

    private void timKiemKhachHangBtnActionPerformed(ActionEvent evt) {
        ArrayList<KhachHang> tatCaKhachHang = KhachHang.layToanBoKhachHang();
        ArrayList<KhachHang> dsCanHienThi = new ArrayList<>();

        for (KhachHang kh : tatCaKhachHang) {
            if (kh.getTenKH().toLowerCase().contains(this.screen.getTenKhachHangInput().toLowerCase().trim())
                    && kh.getSoDT().toLowerCase().contains(this.screen.getSDTInput().toLowerCase().trim())) {
                dsCanHienThi.add(kh);
            }
        }

        this.screen.printKhachHang(dsCanHienThi);
    }

    private void quayLaiBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        QuanLyHoaDon QuanLyHoaDonScreen = new QuanLyHoaDon();
        QuanLyHoaDonController QuanLyHoaDonController = new QuanLyHoaDonController(QuanLyHoaDonScreen);

        QuanLyHoaDonController.show();
    }

    public void show() {
        this.screen.setVisible(true);
    }

}
