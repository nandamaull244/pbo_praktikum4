/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas7;

/**
 *
 * @author nandamaulana
 */
class PersegiPanjang {
    int hitungKeliling(int p, int l) {
        return 2 * (p + l);
    }
}

public class Soal2 {
    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang();
        int hasil = pp.hitungKeliling(10, 5);
        System.out.println("Keliling: " + hasil);
    }
}

