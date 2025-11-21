/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 *
 * @author nandamaulana
 */
public class ArraySatu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //tiga variasi deklarasi array dalam java
        //1. hanya deklarasi
        int[] angka;
        //2 deklarasi dan inisialisasi
        int[] ukuran = new int[5];
        //3 deklarasi dan inisialisasi denggan nilai langsung
        int[] nilai = {80,75,85};
        
        
        //soal no 2
        String[] mobil = {"Tesla","Suzuki","Civic","Mazda","BMW"};
        mobil[1] = "Toyota";
        System.out.println(mobil[1]);
        
        //soal no 3
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Masukkan jumlah elemen: ");
        int n = input.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan elemen ke-" + i + ": ");
            list.add(input.nextInt());
        }

        // Tampilkan nilai terbesar & terkecil + index
        int max = Collections.max(list);
        int min = Collections.min(list);

        int indexMax = list.indexOf(max);
        int indexMin = list.indexOf(min);

        System.out.println("\nNilai terbesar: " + max + " (index " + indexMax + ")");
        System.out.println("Nilai terkecil: " + min + " (index " + indexMin + ")");

        // Hitung total dan rata-rata
        int total = 0;
        for (int val : list) total += val;

        double rata2 = (double) total / list.size();

        System.out.println("Jumlah semua elemen: " + total);
        System.out.println("Rata-rata: " + rata2);


        // Jumlah elemen indeks genap (untuk NPM ganjil)
        int sumIndeksGenap = 0;
        for (int i = 0; i < list.size(); i += 2)
            sumIndeksGenap += list.get(i);

        System.out.println("Jumlah elemen indeks genap: " + sumIndeksGenap);

        // Cek apakah jumlah tertentu ganjil atau genap
        int cek = sumIndeksGenap; 
        System.out.println("Nilai " + cek + " adalah: " + (cek % 2 == 0 ? "Genap" : "Ganjil"));

        // Sort Ascending
        Collections.sort(list);
        System.out.println("List setelah diurutkan ascending: " + list);
    
        
    }
}
