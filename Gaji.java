package tugas4;
import java.util.Scanner;

public class Gaji {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan NIK : ");
        String nik = input.nextLine();
        
        System.out.print("Masukan Nama : ");
        String nama = input.nextLine();
        
        System.out.print("Kode golongan (1-4) : ");
        int kg = input.nextInt();
        input.nextLine(); // clear buffer
        
        System.out.print("Status pernikahan (Menikah/Belum menikah/Cerai) : ");
        String sp = input.nextLine();
        
        System.out.print("Jumlah anak : ");
        int ja = input.nextInt();
        
        double gajiPokok = 0;
        double tunjanganPasangan = 0;
        double tunjanganAnak = 0;
        double gajiBersih = 0;
        
        // Menentukan gaji pokok berdasarkan kode golongan
        switch (kg) {
            case 1:
                gajiPokok = 1200000;
                break;
            case 2:
                gajiPokok = 1500000;
                break;
            case 3:
                gajiPokok = 1750000;
                break;
            case 4:
                gajiPokok = 2000000;
                break;
            default:
                System.out.println("Kode golongan tidak valid!");
                return;
        }
        
        // Hitung tunjangan pasangan (10% dari gaji pokok jika menikah)
        if (sp.equalsIgnoreCase("Menikah") || sp.equalsIgnoreCase("Menikah dan punya anak")) {
            tunjanganPasangan = 0.10 * gajiPokok;
        }
        
        // Hitung tunjangan anak (5% gaji pokok x jumlah anak)
        tunjanganAnak = 0.05 * gajiPokok * ja;
        
        // Gaji bersih = gaji pokok + tunjangan pasangan + tunjangan anak
        gajiBersih = gajiPokok + tunjanganPasangan + tunjanganAnak;
        
        // Tampilkan hasil
        System.out.println("\n=== SLIP GAJI KARYAWAN ===");
        System.out.println("NIK              : " + nik);
        System.out.println("Nama             : " + nama);
        System.out.println("Kode Golongan    : " + kg);
        System.out.println("Status Pernikahan: " + sp);
        System.out.println("Jumlah Anak      : " + ja);
        System.out.println("------------------------------");
        System.out.println("Gaji Pokok       : Rp" + gajiPokok);
        System.out.println("Tunjangan Pasangan: Rp" + tunjanganPasangan);
        System.out.println("Tunjangan Anak   : Rp" + tunjanganAnak);
        System.out.println("------------------------------");
        System.out.println("Gaji Bersih      : Rp" + gajiBersih);
    }
}
