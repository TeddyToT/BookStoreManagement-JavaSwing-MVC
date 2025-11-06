/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author TuanMinh
 */
public class BanHang extends NhanVien{
       
    public BanHang() {
    }
    
    @Override
    public void tinhLuong() {
        this.setLuongHangThang(this.getLuongCoBan()+this.getSoNgayLam()*30000);
    }
}
