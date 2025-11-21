package tugas6;

import java.util.Scanner;

public class Matriks {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah baris: ");
        int baris = in.nextInt();

        System.out.print("Masukkan jumlah kolom: ");
        int kolom = in.nextInt();

        int[][] matriks = new int[baris][kolom];

        System.out.println("\nMasukkan elemen matriks:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("[" + i + "][" + j + "] = ");
                matriks[i][j] = in.nextInt();
            }
        }
        System.out.println("");
        for(int i = 0; i<baris; i++){
            for(int j = 0; j<kolom; j++){
                System.out.print("[" + matriks[i][j]+ "]");
            }
            System.out.println();
        }

        int total = 0;
        for (int[] row : matriks) {
            for (int val : row) {
                total += val;
            }
        }

        System.out.println("\nTotal penjumlahan seluruh elemen matriks = " + total);
    }
}
