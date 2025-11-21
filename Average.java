package tugas6;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Average {

    public static void main(String[]args) {
        Scanner in = new Scanner(System.in);

        ArrayList<Double> data = new ArrayList<>();

        System.out.print("Masukkan jumlah bilangan yang ingin dirata-ratakan: ");
        int n = in.nextInt();

        System.out.println("Masukkan bilangan satu per satu:");

        for (int i = 0; i < n; i++) {
            try {
                System.out.print("Bilangan ke-" + (i + 1) + ": ");
                data.add(in.nextDouble());  // jika bukan bilangan → error ditangkap
            } catch (InputMismatchException e) {
                System.out.println("Input bukan bilangan! Silakan ulang dari awal.");
                return; // keluar program sesuai instruksi soal (error handling)
            }
        }

        double total = 0;
        for (double x : data) total += x;

        double rata = total / data.size();

        System.out.println("\nNilai rata-rata = " + rata);
    }
}
