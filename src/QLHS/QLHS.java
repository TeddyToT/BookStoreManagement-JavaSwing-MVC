package QLHS;

import Model.InitConnect;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import Controller.DangNhapController;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import view.*;

/**
 *
 * @author TuanMinh
 */
public class QLHS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {        
        if (InitConnect.connectDB() != null) {
            DangNhap dangNhapScreen = new DangNhap();
            DangNhapController dangNhapController = new DangNhapController(dangNhapScreen);
            dangNhapController.show();
        }
    }

}
