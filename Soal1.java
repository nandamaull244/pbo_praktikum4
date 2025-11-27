/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas7;

/**
 *
 * @author nandamaulana
 */
class Mobil {
    String merk;
    int tahun;

    void info() {
        System.out.println("Merk: " + merk);
        System.out.println("Tahun: " + tahun);
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Mobil m = new Mobil();
        m.merk = "Toyota";
        m.tahun = 2020;
        m.info();
    }
}

