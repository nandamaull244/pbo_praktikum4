/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas7;

/**
 *
 * @author nandamaulana
 */
import java.util.Scanner;

class Mahasiswa {
    String nama;
    String npm;
    String kelas;

    Mahasiswa(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampil() {
        System.out.println("Nama: " + this.nama);
        System.out.println("NPM: " + this.npm);
        System.out.println("Kelas: " + this.kelas);
    }
}

public class Soal7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama = sc.nextLine();
        String npm = sc.nextLine();
        String kelas = sc.nextLine();

        Mahasiswa m = new Mahasiswa(nama, npm, kelas);
        m.tampil();
    }
}

