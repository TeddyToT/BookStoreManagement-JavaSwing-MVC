/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.*;
import Controller.ThemSachController;
import Model.NhanVien;
import Model.Sach;
import javax.swing.JOptionPane;

/**
 *
 * @author TuanMinh
 */
public class ThemSachController {

    private ThemSach screen;

    public ThemSachController(ThemSach screen) {
        this.screen = screen;

        this.screen.quayLai(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quayLaiBtnActionPerformed(e);
            }
        });

        this.screen.themSach(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themSachBtnActionPerformed(e);
            }
        });
    }

    private void quayLaiBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        QuanLySach QuanLySachScreen = new QuanLySach();
        QuanLySachController QuanLySachController = new QuanLySachController(QuanLySachScreen);

        QuanLySachController.show();
    }

    private void themSachBtnActionPerformed(ActionEvent evt) {
        if (!this.screen.getNamXBInput().matches("\\d+")) {
            JOptionPane.showMessageDialog(screen, "Vui lòng nhập đúng năm xuất bản");
            return;
        }

        if (!this.screen.getTonKhoInput().matches("\\d+")) {
            JOptionPane.showMessageDialog(screen, "Vui lòng nhập đúng số sách tồn kho");
            return;
        }
        
        if (!this.screen.getGiaInput().matches("\\d+(\\.\\d+)?")) {
            JOptionPane.showMessageDialog(screen, "Vui lòng nhập đúng đơn giá");
            return;
        }

        Sach s = new Sach();

        s.setTenSach(
                this.screen.getTenSachInput());
        s.setTacGia(
                this.screen.getTacGiaInput());
        s.setTenNXB(
                this.screen.getTenNXBInput());
        s.setNamXB(Integer.parseInt(this.screen.getNamXBInput()));
        s.setTheLoai(
                this.screen.getTheLoaiInput());
        s.setDonGia(Double.parseDouble(this.screen.getGiaInput()));
        s.setTonKho(Integer.parseInt(this.screen.getTonKhoInput()));

        int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn thêm", "Xác nhận thêm",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (res == JOptionPane.YES_OPTION) {
            if (Sach.themSach(s)) {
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
