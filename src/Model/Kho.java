/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author TuanMinh
 */
public class Kho extends NhanVien{
    private double heSoTN;
    
    public Kho() {
    }

    public double getHeSoTN() {
        return heSoTN;
    }

    public void setHeSoTN(double heSoTN) {
        this.heSoTN = heSoTN;
    }

    
    
    @Override
    public void tinhLuong() {
        this.setLuongHangThang(this.getLuongCoBan()*(1+heSoTN)+this.getSoNgayLam()*10000);
    }
}
