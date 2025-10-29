package tugas4;
import java.util.Scanner;

public class BangunDatar
        
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        double luas = 0;
        
        System.out.println("=== PROGRAM PERHITUNGAN LUAS BANGUN DATAR ===");
        System.out.println("1. Luas Persegi");
        System.out.println("2. Luas Segitiga");
        System.out.println("3. Luas Lingkaran");
        System.out.println("4. Luas Trapesium");
        System.out.println("5. Luas Layang-layang");
        System.out.print("Pilih menu (1-5): ");
        pilihan = input.nextInt();
        
        switch (pilihan) {
            case 1:
                System.out.println("\n--- Luas Persegi ---");
                System.out.print("Masukkan sisi: ");
                double sisi = input.nextDouble();
                luas = sisi * sisi;
                System.out.println("Luas persegi = " + luas);
                break;
                
            case 2:
                System.out.println("\n--- Luas Segitiga ---");
                System.out.print("Masukkan alas: ");
                double alas = input.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double tinggi = input.nextDouble();
                luas = 0.5 * alas * tinggi;
                System.out.println("Luas segitiga = " + luas);
                break;
                
            case 3:
                System.out.println("\n--- Luas Lingkaran ---");
                System.out.print("Masukkan jari-jari: ");
                double r = input.nextDouble();
                luas = 3.14 * r * r;
                System.out.println("Luas lingkaran = " + luas);
                break;
                
            case 4:
                System.out.println("\n--- Luas Trapesium ---");
                System.out.print("Masukkan sisi atas: ");
                double atas = input.nextDouble();
                System.out.print("Masukkan sisi bawah: ");
                double bawah = input.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double t = input.nextDouble();
                luas = 0.5 * (atas + bawah) * t;
                System.out.println("Luas trapesium = " + luas);
                break;
                
            case 5:
                System.out.println("\n--- Luas Layang-layang ---");
                System.out.print("Masukkan diagonal 1: ");
                double d1 = input.nextDouble();
                System.out.print("Masukkan diagonal 2: ");
                double d2 = input.nextDouble();
                luas = 0.5 * d1 * d2;
                System.out.println("Luas layang-layang = " + luas);
                break;
                
            default:
                System.out.println("Pilihan tidak valid!");
                break;
        }
    }
}
