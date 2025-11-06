/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.*;
import Controller.QuanLySachController;
import Model.Sach;
import Model.TaiKhoan;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author TuanMinh
 */
public class QuanLySachController {

    private QuanLySach screen;

    public QuanLySachController(QuanLySach screen) {
        this.screen = screen;

        this.screen.printSach(Sach.layToanBoSach());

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

        this.screen.themSach(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themSachBtnActionPerformed(e);
            }
        });

        this.screen.timKiem(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timKiemBtnActionPerformed(e);
            }
        });

        this.screen.suaSach(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                suaBtnActionPerformed(e);
            }
        });

        this.screen.xoaSach(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                xoaBtnActionPerformed(e);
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
        if (!TaiKhoan.getQuyenTaiKhoanHienTai().equals("BanHang")) {
            if (this.screen.getSachIdSelectedRowOfTableSach() != null) {
                Sach s = new Sach();

                s.setMaSach(this.screen.getSachIdSelectedRowOfTableSach().trim());
                s.setTenSach(this.screen.getTenSachInput());
                s.setTacGia(this.screen.getTacGiaInput());
                s.setTenNXB(this.screen.getNXBInput());
                s.setNamXB(Integer.parseInt(this.screen.getNamXBInput()));
                s.setTheLoai(this.screen.convertTheLoaiToKhongDau(this.screen.getTheLoaiInput()));
                s.setDonGia(Double.parseDouble(this.screen.getGiaBanInput()));
                s.setTonKho(Integer.parseInt(this.screen.getTonKhoInput()));

                int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn sửa", "Xác nhận sửa",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                if (res == JOptionPane.YES_OPTION) {
                    if (Sach.suaSach(s)) {
                        this.screen.printSach(Sach.layToanBoSach());
                        JOptionPane.showMessageDialog(screen, "Sửa thành công");
                    } else {
                        JOptionPane.showMessageDialog(screen, "Sửa thất bại");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(screen, "Vui lòng chọn sách");
            }
        } else {
            JOptionPane.showMessageDialog(screen, "Bạn không có quyền này");
        }
    }

    private void xoaBtnActionPerformed(ActionEvent evt) {
        if (!TaiKhoan.getQuyenTaiKhoanHienTai().equals("BanHang")) {
            if (this.screen.getSachIdSelectedRowOfTableSach() != null) {
                int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn xóa", "Xác nhận xóa",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                if (res == JOptionPane.YES_OPTION) {
                    if (Sach.xoaSach(this.screen.getSachIdSelectedRowOfTableSach())) {
                        this.screen.printSach(Sach.layToanBoSach());
                        JOptionPane.showMessageDialog(screen, "Xóa thành công");
                    } else {
                        JOptionPane.showMessageDialog(screen, "Xóa thất bại");
                    }
                }

            } else {
                JOptionPane.showMessageDialog(screen, "Vui lòng chọn sách");
            }
        } else {
            JOptionPane.showMessageDialog(screen, "Bạn không có quyền này");
        }
    }

    private void refreshBtnActionPerformed(ActionEvent evt) {
        this.screen.resetSearchBlank();
        this.screen.printSach(Sach.layToanBoSach());
    }
    
    public String convertTheLoaiToCoDau(String theLoai) {
        if(theLoai.equals("KhoaHoc"))
            return "Khoa học";
        
        if(theLoai.equals("KinhDi"))
            return "Kinh Dị";
        
        if(theLoai.equals("KinhTe"))
            return "Kinh Tế";
        
        if(theLoai.equals("LichSu"))
            return "Lịch sử";
        
        if(theLoai.equals("NauAn"))
            return "Nấu ăn";
        
        if(theLoai.equals("NgonTinh"))
            return "Ngôn tính";
        
        if(theLoai.equals("SachHoc"))
            return "Sách học";
        
        if(theLoai.equals("YHoc"))
            return "Y học";
        
        return theLoai;
    }

    private void timKiemBtnActionPerformed(ActionEvent evt) {
        ArrayList<Sach> tatCaSach = Sach.layToanBoSach();
        ArrayList<Sach> dsCanHienThi = new ArrayList<>();

        for (Sach s : tatCaSach) {
            if (s.getTenSach().toLowerCase().contains(this.screen.getTenSachField().toLowerCase().trim())
                    && convertTheLoaiToCoDau(s.getTheLoai()).toLowerCase().contains(this.screen.getTheLoaiField().toLowerCase().trim())
                    && s.getTacGia().toLowerCase().contains(this.screen.getTacGiaField().toLowerCase().trim())) {
                dsCanHienThi.add(s);
            }
        }

        this.screen.printSach(dsCanHienThi);
    }

    private void themSachBtnActionPerformed(ActionEvent evt) {
        if (!TaiKhoan.getQuyenTaiKhoanHienTai().equals("BanHang")) {
            screen.setVisible(false);

            ThemSach themSachScreen = new ThemSach();
            ThemSachController themSachController = new ThemSachController(themSachScreen);

            themSachController.show();
        } else {
            JOptionPane.showMessageDialog(screen, "Bạn không có quyền này");
        }
    }

    public void show() {
        this.screen.setVisible(true);
    }

}
