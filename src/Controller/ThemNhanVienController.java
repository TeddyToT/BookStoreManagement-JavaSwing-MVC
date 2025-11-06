/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.ThemNhanVien;
import Controller.ThemNhanVienController;
import Model.BanHang;
import Model.Kho;
import Model.NhanVien;
import javax.swing.JOptionPane;
import view.QuanLyNhanVien;

/**
 *
 * @author TuanMinh
 */
public class ThemNhanVienController {

    private ThemNhanVien screen;

    public ThemNhanVienController(ThemNhanVien screen) {
        this.screen = screen;

        this.screen.quayLai(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quayLaiBtnActionPerformed(e);
            }
        });

        this.screen.themNhanVien(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themNhanVienBtnActionPerformed(e);
            }
        });

        this.screen.onChangeChucVuInput(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chucVuInputActionPerformed(e);
            }
        });
    }

    private void chucVuInputActionPerformed(ActionEvent evt) {
        this.screen.clearHSTNInput();

        if (this.screen.getChucVuInput() != null) {
            if (this.screen.getChucVuInput().equals("Kho")) {
                this.screen.showHSTNInput();
            } else {
                this.screen.hiddenHSTNInput();
            }
        } else {
            this.screen.showHSTNInput();
        }
    }

    private void quayLaiBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        QuanLyNhanVien QuanLyNhanVienScreen = new QuanLyNhanVien();
        QuanLyNhanVienController QuanLyNhanVienController = new QuanLyNhanVienController(QuanLyNhanVienScreen);

        QuanLyNhanVienController.show();
    }

    private void themNhanVienBtnActionPerformed(ActionEvent evt) {
        if (this.screen.getHoTenInput().equals("")) {
            JOptionPane.showMessageDialog(screen, "Vui lòng nhập tên nhân viên");
            return;
        }

        if (this.screen.getChucVuInput() == null) {
            JOptionPane.showMessageDialog(screen, "Vui lòng chọn chức vụ");
            return;
        }

        if (!this.screen.getSDTInput().matches("^(0|\\+84)(\\s|\\.)?((3[2-9])|(5[689])|(7[06-9])|(8[1-689])|(9[0-46-9]))(\\d)(\\s|\\.)?(\\d{3})(\\s|\\.)?(\\d{3})$")) {
            JOptionPane.showMessageDialog(screen, "Vui lòng nhập đúng số điện thoại");
            return;
        }
        
        if (!this.screen.getNgayVaoLamInput().matches("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/(\\d{4})$")) {
            JOptionPane.showMessageDialog(screen, "Vui lòng nhập đúng ngày vào làm");
            return;
        }
        
        if (!this.screen.getSoNgayLamInput().matches("\\d+") && Integer.parseInt(this.screen.getSoNgayLamInput())<=31) {
            JOptionPane.showMessageDialog(screen, "Vui lòng nhập đúng số ngày làm");
            return;
        }

        if (this.screen.getChucVuInput().equals("Kho")) {
            Kho nv = new Kho();

            nv.setTenNV(this.screen.getHoTenInput());
            nv.setChucVu(this.screen.getChucVuInput());
            nv.setSoDT(this.screen.getSDTInput());
            nv.setNgayVaoLam(this.screen.getNgayVaoLamInput());
            nv.setSoNgayLam(Integer.parseInt(this.screen.getSoNgayLamInput()));
            nv.setHeSoTN(Double.parseDouble(this.screen.getHSTNInput()));
            nv.setLuongCoBan(Double.parseDouble(this.screen.getLuongCoBanInput()));

            nv.tinhLuong();

            int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn thêm", "Xác nhận thêm",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (res == JOptionPane.YES_OPTION) {
                if (NhanVien.themNhanVien(nv)) {
                    JOptionPane.showMessageDialog(screen, "Thêm thành công");
                } else {
                    JOptionPane.showMessageDialog(screen, "Thêm thất bại");
                }
            }
        } else {
            BanHang nv = new BanHang();

            nv.setTenNV(this.screen.getHoTenInput());
            nv.setChucVu(this.screen.getChucVuInput());
            nv.setSoDT(this.screen.getSDTInput());
            nv.setNgayVaoLam(this.screen.getNgayVaoLamInput());
            nv.setSoNgayLam(Integer.parseInt(this.screen.getSoNgayLamInput()));
            nv.setLuongCoBan(Double.parseDouble(this.screen.getLuongCoBanInput()));

            nv.tinhLuong();

            int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn thêm", "Xác nhận thêm",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (res == JOptionPane.YES_OPTION) {
                if (NhanVien.themNhanVien(nv)) {
                    JOptionPane.showMessageDialog(screen, "Thêm thành công");
                } else {
                    JOptionPane.showMessageDialog(screen, "Thêm thất bại");
                }
            }
        }

    }

    public void show() {
        this.screen.setVisible(true);
    }

}
