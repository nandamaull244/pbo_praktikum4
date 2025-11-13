package tugas5;
import java.util.Scanner;

public class MinMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        System.out.println("Masukkan 10 bilangan:");
        for (int i = 0; i < 10; i++) {
            int n = input.nextInt();
            if (n > max) max = n;
            if (n < min) min = n;
        }
        System.out.println("Bilangan terbesar: " + max);
        System.out.println("Bilangan terkecil: " + min);
        input.close();
    }
}
