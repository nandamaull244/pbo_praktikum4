package tugas4;
import java.util.Scanner;

public class KomisiSalesman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan nama salesman : ");
        String nama = input.nextLine();
        
        System.out.print("Masukkan total penjualan hari ini (Rp): ");
        double penjualan = input.nextDouble();
        
        double jasa = 0;
        double komisi = 0;
        double totalPendapatan = 0;
        
        //  komisi dan jasa berdasarkan total penjualan
        if (penjualan <= 2000000) {
            jasa = 100000;
            komisi = 0.10 * penjualan;
        } else if (penjualan > 2000000 && penjualan <= 5000000) {
            jasa = 200000;
            komisi = 0.15 * penjualan;
        } else if (penjualan > 5000000) {
            jasa = 300000;
            komisi = 0.20 * penjualan;
        } else {
            System.out.println("Input penjualan tidak valid.");
            return;
        }
        
        totalPendapatan = jasa + komisi;
        
        // hasil
        System.out.println("\n=== LAPORAN PENDAPATAN SALESMAN ===");
        System.out.println("Nama Salesman     : " + nama);
        System.out.println("Total Penjualan   : Rp" + String.format("%,.0f", penjualan));
        System.out.println("Uang Jasa         : Rp" + String.format("%,.0f", jasa));
        System.out.println("Komisi Penjualan  : Rp" + String.format("%,.0f", komisi));
        System.out.println("---------------------------------------");
        System.out.println("Total Pendapatan  : Rp" + String.format("%,.0f", totalPendapatan));
    }
}
