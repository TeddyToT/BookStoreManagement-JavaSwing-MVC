/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.ThemKhachHang;
import view.QuanLySach;
import Controller.ThemKhachHangController;
import Model.KhachHang;
import Model.NhanVien;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import view.QuanLyKhachHang;

/**
 *
 * @author TuanMinh
 */
public class ThemKhachHangController {

    private ThemKhachHang screen;

    public ThemKhachHangController(ThemKhachHang screen) {
        this.screen = screen;

        this.screen.quayLai(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quayLaiBtnActionPerformed(e);
            }
        });

        this.screen.themKhachHang(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themKhachHangBtnActionPerformed(e);
            }
        });
    }

    private void quayLaiBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        QuanLyKhachHang QuanLyKhachHangScreen = new QuanLyKhachHang();
        QuanLyKhachHangController QuanLyKhachHangController = new QuanLyKhachHangController(QuanLyKhachHangScreen);

        QuanLyKhachHangController.show();
    }

    private void themKhachHangBtnActionPerformed(ActionEvent evt) {
        if (!this.screen.getSoDienThoaiInput().matches("^(0|\\+84)(\\s|\\.)?((3[2-9])|(5[689])|(7[06-9])|(8[1-689])|(9[0-46-9]))(\\d)(\\s|\\.)?(\\d{3})(\\s|\\.)?(\\d{3})$")) {
            JOptionPane.showMessageDialog(screen, "Vui lòng nhập đúng số điện thoại");
            return;
        }

        KhachHang kh = new KhachHang();

        kh.setTenKH(this.screen.getHoTenInput());
        kh.setDiaChi(this.screen.getDiaChiInput());
        kh.setSoDT(this.screen.getSoDienThoaiInput());

        String currentDate = LocalDate.now().toString();

        String ngay[] = currentDate.split("-");

        String temp = ngay[0];
        ngay[0] = ngay[2];
        ngay[2] = temp;
        
        kh.setNgayDK(String.join("/", ngay));

        int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn thêm", "Xác nhận thêm",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (res == JOptionPane.YES_OPTION) {
            if (KhachHang.themKhachHang(kh)) {
                JOptionPane.showMessageDialog(screen, "Thêm thành công");
            } else {
                JOptionPane.showMessageDialog(screen, "Thêm thất bại");
            }
        }
    }

    public void show() {
        this.screen.setVisible(true);
    }

}
