/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas7;

/**
 *
 * @author nandamaulana
 */
class Rekursif {
    int hitung(int n) {
        if (n == 0) return 0;
        return n + hitung(n - 1);
    }
}

public class Soal5 {
    public static void main(String[] args) {
        Rekursif r = new Rekursif();
        int hasil = r.hitung(5);
        System.out.println("Hasil: " + hasil);
    }
}

