package tugas4;
import java.util.Scanner;
public class Bilangan {
    public static void main(String[] args) {
        int bil;
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukkan bilangan :");
        bil = input.nextInt();
        
        if(bil%2 == 0){
            System.out.println("Angka " + bil + " adalah bilangan genap");
        } else {
            System.out.println("Angka " + bil + " adalah bilangan ganjil");
        }
    }
}
