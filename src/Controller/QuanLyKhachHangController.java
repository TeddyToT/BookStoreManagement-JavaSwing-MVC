/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.*;
import Controller.QuanLyKhachHangController;
import Model.KhachHang;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author TuanMinh
 */
public class QuanLyKhachHangController {

    private QuanLyKhachHang screen;

    public QuanLyKhachHangController(QuanLyKhachHang screen) {
        this.screen = screen;

        this.screen.printKhachHang(KhachHang.layToanBoKhachHang());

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

        this.screen.themKhachHang(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themKhachHangBtnActionPerformed(e);
            }
        });

        this.screen.timKiem(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timKiemBtnActionPerformed(e);
            }
        });

        this.screen.suaKhachHang(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                suaBtnActionPerformed(e);
            }
        });
    }

    private void quayLaiBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        TrangChu trangChuScreen = new TrangChu();
        TrangChuController trangChuController = new TrangChuController(trangChuScreen);

        trangChuController.show();
    }

    private void suaBtnActionPerformed(ActionEvent evt) {
        if (this.screen.getKhachHangIdSelectedRowOfTableKhachHang()!= null) {
            KhachHang kh = new KhachHang();

            kh.setMaKH(this.screen.getKhachHangIdSelectedRowOfTableKhachHang().trim());
            kh.setTenKH(this.screen.getHoTenInput());
            kh.setSoDT(this.screen.getSDTInput());
            kh.setDiaChi(this.screen.getDiaChiInput());
            
            kh.setNgayDK(this.screen.getNgayDKInput());

            int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn sửa", "Xác nhận sửa",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (res == JOptionPane.YES_OPTION) {
                if (KhachHang.suaKhachHang(kh)) {
                    this.screen.printKhachHang(KhachHang.layToanBoKhachHang());
                    JOptionPane.showMessageDialog(screen, "Sửa thành công");
                } else {
                    JOptionPane.showMessageDialog(screen, "Sửa thất bại");
                }
            }
        } else {
            JOptionPane.showMessageDialog(screen, "Vui lòng chọn khách hàng");
        }
    }

    private void refreshBtnActionPerformed(ActionEvent evt) {
        this.screen.resetSearchBlank();
        this.screen.printKhachHang(KhachHang.layToanBoKhachHang());
    }

    private void timKiemBtnActionPerformed(ActionEvent evt) {
        ArrayList<KhachHang> tatCaKhachHang = KhachHang.layToanBoKhachHang();
        ArrayList<KhachHang> dsCanHienThi = new ArrayList<>();

        for (KhachHang kh : tatCaKhachHang) {
            if (kh.getTenKH().toLowerCase().contains(this.screen.getTenKhachField().toLowerCase().trim())
                    && kh.getSoDT().toLowerCase().contains(this.screen.getSDTField().toLowerCase().trim())) {
                dsCanHienThi.add(kh);
            }
        }

        this.screen.printKhachHang(dsCanHienThi);
    }

    private void themKhachHangBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        ThemKhachHang themKhachHangScreen = new ThemKhachHang();
        ThemKhachHangController themKhachHangController = new ThemKhachHangController(themKhachHangScreen);

        themKhachHangController.show();
    }

    public void show() {
        this.screen.setVisible(true);
    }

}
