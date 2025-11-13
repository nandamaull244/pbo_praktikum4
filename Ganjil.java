package tugas5;
import java.util.Scanner;

public class Ganjil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan banyak angka: ");
        int jumlah = input.nextInt();
        int sum = 0;
        System.out.print("Angka ganjil: ");
        for (int i = 1; i <= jumlah * 2; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
                sum += i;
            }
        }
        System.out.println("\nTotal penjumlahan: " + sum);
        input.close();
    }
}
