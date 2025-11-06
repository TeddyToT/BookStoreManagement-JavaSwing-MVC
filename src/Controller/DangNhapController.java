/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.*;
import Model.InitConnect;
import Model.TaiKhoan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author TuanMinh
 */
public class DangNhapController {

    private DangNhap screen;

    public DangNhapController(DangNhap screen) {
        this.screen = screen;

        this.screen.dangNhap(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dangNhapBtnActionPerformed(e);
            }
        });
    }

    private void dangNhapBtnActionPerformed(java.awt.event.ActionEvent evt) {
        String username = screen.getTaiKhoanFieldValue();
        String password = screen.getMatKhauFieldValue();

        boolean loginSuccess = TaiKhoan.kiemTraDangNhap(username, password);

        if (loginSuccess) 
        {
            screen.setVisible(false);

            TrangChu trangChuScreen = new TrangChu();
            TrangChuController trangChuController = new TrangChuController(trangChuScreen);

            trangChuController.show();

        } else {
            JOptionPane.showMessageDialog(screen, "Đăng nhập thất bại!");
        }
    }

    public void show() {
        this.screen.setVisible(true);
    }

}
