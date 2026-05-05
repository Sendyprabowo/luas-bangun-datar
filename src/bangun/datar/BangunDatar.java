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
                + "2. segitiga\n"
                + "3. lingkaran\n"
                + "masukkan nomor pilihan\n");
        int menu = Integer.parseInt(pilihan);
        
        switch(menu){
           /* case 1:
                String sisiStr = JOptionPane.showInputDialog(null,"masukkan sisi persegi panjang  :");
                double sisi = Double.parseDouble(sisiStr);
                double luasPersegi = hitungluasPersegi(sisi);
                tampilkanHasil("persegi",luasPersegi);
                break;*/
            case 2:
                String pStr = JOptionPane.showInputDialog("masukkan panjang  :");
                String lStr = JOptionPane.showInputDialog("masukkan lebar  :");
                double p = Double.parseDouble(pStr);
                double l = Double.parseDouble(lStr);
                double luaspp = hitungLuasPersegiPanjang(p,l);
                tampilkanHasil("persegi panjang",luaspp);
                break;
                
            case 3:
                String alasStr = JOptionPane.showInputDialog("masukkan alas segitiga :");
                String tinggiStr = JOptionPane.showInputDialog("masukkan tinggi segitiga  :");
                double alas = Double.parseDouble(alasStr);
                double tinggi = Double.parseDouble(tinggiStr);
                double luasSegitiga = hitungLuasSegitiga(alas,tinggi);
                tampilkanHasil("segitiga",luasSegitiga);
                break;
                
            case 4:
                String rStr = JOptionPane.showInputDialog("masukkan jari jari lingkaran");
                double r = Double.parseDouble(rStr);
                double luasLingkaran = hitungLuasLingkaran(r);
                tampilkanHasil("lingkaran",luasLingkaran);
                break;
                
            default:
                JOptionPane.showMessageDialog(null,"pilihan salah");
        }
    }

   

   

    public static double hitungLuasPersegiPanjang(double p, double l) {
      return p * l ;
    }

    public static double hitungLuasSegitiga(double alas, double tinggi) {
        return 0.5 * alas * tinggi;
    }

    public static double hitungLuasLingkaran(double r) {
    return Math.PI * r * r;
    }

    public static void tampilkanHasil(String namaBangun, double luas) {
       JOptionPane.showMessageDialog(null,""
               + "luas " + namaBangun + " = " + luas);
    }
    
}
