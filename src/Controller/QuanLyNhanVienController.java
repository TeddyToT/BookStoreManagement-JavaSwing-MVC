/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.*;
import Controller.QuanLyNhanVienController;
import Model.*;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author TuanMinh
 */
public class QuanLyNhanVienController {

    private QuanLyNhanVien screen;

    public QuanLyNhanVienController(QuanLyNhanVien screen) {
        this.screen = screen;

        this.screen.printNhanVien(NhanVien.layToanBoNhanVien());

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

        this.screen.themNhanVien(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themNhanVienBtnActionPerformed(e);
            }
        });

        this.screen.timKiem(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timKiemBtnActionPerformed(e);
            }
        });

        this.screen.suaNhanVien(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                suaBtnActionPerformed(e);
            }
        });

        this.screen.xoaNhanVien(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                xoaBtnActionPerformed(e);
            }
        });

        this.screen.onChangeChucVuInput(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chucVuInputActionPerformed(e);
            }
        });
    }

    private void quayLaiBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        TrangChu trangChuScreen = new TrangChu();
        TrangChuController trangChuController = new TrangChuController(trangChuScreen);

        trangChuController.show();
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

    private void suaBtnActionPerformed(ActionEvent evt) {
        if (this.screen.getNhanVienIdSelectedRowOfNhanVienTable() != null) {
            if (this.screen.getChucVuInput() != null) {
                if (this.screen.getChucVuInput().trim().equals("Kho")) {
                    Kho nv = new Kho();

                    nv.setMaNV(this.screen.getNhanVienIdSelectedRowOfNhanVienTable().trim());
                    nv.setTenNV(this.screen.getTenNVInput().trim());

                    if (this.screen.getChucVuInput() != null) {
                        nv.setChucVu(this.screen.getChucVuInput().trim());
                    } else {
                        JOptionPane.showMessageDialog(screen, "Vui lòng chọn chức vụ");
                        return;
                    }

                    nv.setSoDT(this.screen.getSDTInput().trim());
                    nv.setNgayVaoLam(this.screen.getNgVLInput().trim());
                    nv.setSoNgayLam(Integer.parseInt(this.screen.getSoNgayLamInput()));
                    nv.setLuongCoBan(Double.parseDouble(this.screen.getLuongCBInput()));
                    nv.setLuongHangThang(Double.parseDouble(this.screen.getLuongInput()));

                    if (this.screen.getChucVuInput().equals("Kho")) {
                        if (this.screen.getHSTNInput().equals("")) {
                            JOptionPane.showMessageDialog(screen, "Nhân viên kho cần có hệ số trách nhiệm");
                            return;
                        } else {
                            nv.setHeSoTN(Double.parseDouble(this.screen.getHSTNInput()));
                        }
                    }

                    int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn sửa", "Xác nhận sửa",
                            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                    if (res == JOptionPane.YES_OPTION) {
                        if (NhanVien.suaMotNhanVien(nv)) {
                            this.screen.printNhanVien(NhanVien.layToanBoNhanVien());
                            JOptionPane.showMessageDialog(screen, "Sửa thành công");
                        } else {
                            JOptionPane.showMessageDialog(screen, "Sửa thất bại");
                        }
                    }
                } else {
                    BanHang nv = new BanHang();

                    nv.setMaNV(this.screen.getNhanVienIdSelectedRowOfNhanVienTable().trim());
                    nv.setTenNV(this.screen.getTenNVInput().trim());

                    if (this.screen.getChucVuInput() != null) {
                        nv.setChucVu(this.screen.getChucVuInput().trim());
                    } else {
                        JOptionPane.showMessageDialog(screen, "Vui lòng chọn chức vụ");
                        return;
                    }

                    nv.setSoDT(this.screen.getSDTInput().trim());
                    nv.setNgayVaoLam(this.screen.getNgVLInput().trim());
                    nv.setSoNgayLam(Integer.parseInt(this.screen.getSoNgayLamInput()));
                    nv.setLuongCoBan(Double.parseDouble(this.screen.getLuongCBInput()));
                    nv.setLuongHangThang(Double.parseDouble(this.screen.getLuongInput()));

                    int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn sửa", "Xác nhận sửa",
                            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                    if (res == JOptionPane.YES_OPTION) {
                        if (NhanVien.suaMotNhanVien(nv)) {
                            this.screen.printNhanVien(NhanVien.layToanBoNhanVien());
                            JOptionPane.showMessageDialog(screen, "Sửa thành công");
                        } else {
                            JOptionPane.showMessageDialog(screen, "Sửa thất bại");
                        }
                    }
                }
            }
            else{
                JOptionPane.showMessageDialog(screen, "Vui lòng chọn chức vụ");
            }
        } else {
            JOptionPane.showMessageDialog(screen, "Vui lòng chọn nhân viên");
        }
    }

    private void xoaBtnActionPerformed(ActionEvent evt) {
        if (this.screen.getNhanVienIdSelectedRowOfNhanVienTable() != null) {
            int res = JOptionPane.showConfirmDialog(screen, "Bạn có chắc chắn muốn xóa", "Xác nhận xóa",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (res == JOptionPane.YES_OPTION) {
                if (NhanVien.xoaNhanVien(this.screen.getNhanVienIdSelectedRowOfNhanVienTable())) {
                    this.screen.printNhanVien(NhanVien.layToanBoNhanVien());
                    JOptionPane.showMessageDialog(screen, "Xóa thành công");
                } else {
                    JOptionPane.showMessageDialog(screen, "Xóa thất bại");
                }
            }

        } else {
            JOptionPane.showMessageDialog(screen, "Vui lòng chọn nhân viên");
        }
    }

    private void refreshBtnActionPerformed(ActionEvent evt) {
        this.screen.resetSearchBlank();
        this.screen.printNhanVien(NhanVien.layToanBoNhanVien());
    }

    private void timKiemBtnActionPerformed(ActionEvent evt) {
        ArrayList<NhanVien> tatCaNV = NhanVien.layToanBoNhanVien();
        ArrayList<NhanVien> dsCanHienThi = new ArrayList<>();

        for (NhanVien nv : tatCaNV) {
            if (nv.getTenNV().toLowerCase().contains(this.screen.getTenNVField().toLowerCase().trim())
                    && nv.getSoDT().toLowerCase().contains(this.screen.getsoDienThoaiField().toLowerCase().trim())) {
                if (this.screen.getChucVuSelectedItem() == null) {
                    dsCanHienThi.add(nv);
                } else {
                    if (nv.getChucVu().equalsIgnoreCase(this.screen.getChucVuSelectedItem())) {
                        dsCanHienThi.add(nv);
                    }
                }
            }
        }

        this.screen.printNhanVien(dsCanHienThi);
    }

    private void themNhanVienBtnActionPerformed(ActionEvent evt) {
        screen.setVisible(false);

        ThemNhanVien themNhanVienScreen = new ThemNhanVien();
        ThemNhanVienController themNhanVienController = new ThemNhanVienController(themNhanVienScreen);

        themNhanVienController.show();
    }

    public void show() {
        this.screen.setVisible(true);
    }

}
