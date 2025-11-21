package tugas6;
import java.util.Scanner;

public class Siswa {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = in.nextInt();
        in.nextLine(); // clear newline

        String[] nama = new String[n];
        int[] nilai = new int[n];
        String[] status = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nMahasiswa ke-" + (i + 1));
            System.out.print("Nama  : ");
            nama[i] = in.nextLine();

            System.out.print("Nilai : ");
            nilai[i] = in.nextInt();
            in.nextLine();

            if (nilai[i] <= 50) status[i] = "Tidak Lulus";
            else status[i] = "Lulus";
        }

        System.out.println("\n===============================================");
        System.out.println(" No\tNama\t\t\tNilai\tStatus");
        System.out.println("===============================================");

        for (int i = 0; i < n; i++) {
            System.out.printf(" %d\t%-15s\t%d\t%s\n",
                    (i + 1), nama[i], nilai[i], status[i]);
        }

        System.out.println("===============================================");
    }
}
