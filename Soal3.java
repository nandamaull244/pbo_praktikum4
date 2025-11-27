/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas7;

/**
 *
 * @author nandamaulana
 */
class TebakLahir {
    int hitung(int bulan, int tanggal) {
        return bulan * 100 + tanggal;
    }
}

public class Soal3 {
    public static void main(String[] args) {
        TebakLahir t = new TebakLahir();
        int hasil = t.hitung(1, 14);
        System.out.println("Hasil: " + hasil);
    }
}
