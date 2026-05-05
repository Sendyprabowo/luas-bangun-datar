/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bangun.datar;
import javax.swing.JOptionPane;
/**
 *
 * @author 240 G9 i5-12
 */
public class BangunDatar {

    private static double luasPP;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // soal bangun datar
        String pilihan = JOptionPane.showInputDialog(null,""
                +"pilih bangun datar  :\n"
                + "1. persegi panjang\n "
                + "2. segitiga"
                + "3. lingkaran"
                + "masukkan nomor pilihan");
        int menu = Integer.parseInt(pilihan);
        
        switch(menu){
            case 1:
                String sisiStr = JOptionPane.showInputDialog(null,"masukkan sisi persegi panjang  :");
                double sisi = Double.parseDouble(sisiStr);
                double luasPersegi = hitungluasPersegi(sisi);
                tampilkanHasil("persegi",luasPersegi);
                break;
            case 2:
                String pStr = JOptionPane.showInputDialog("masukkan panjang");
                String lStr = JOptionPane.showInputDialog("masukkan lebar");
                double p = Double.parseDouble(pStr);
                double l = Double.parseDouble(lStr);
                double luaspp = hitungLuasPersegiPanjang(p,l);
                tampilkanHasil("persegi panjang",luaspp);
                break;
                
            case 3:
                
        }
        
        
        
        
        
        
        
        
        
    }

    private static double hitungluasPersegi(double sisi) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void tampilkanHasil(String persegi, double luasPersegi) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static double hitungLuasPersegiPanjang(double p, double l) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
