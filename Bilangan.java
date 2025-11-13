package tugas5;
import java.util.Scanner;

public class Bilangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah bilangan: ");
        int jml = input.nextInt();
        int total = 0;
        for (int i = 0; i < jml; i++) {
            System.out.print("Bilangan ke-" + (i+1) + ": ");
            total += input.nextInt();
        }
        double rata = (double) total / jml;
        System.out.println("Total: " + total);
        System.out.println("Rata-rata: " + rata);
        input.close();
    }
}
