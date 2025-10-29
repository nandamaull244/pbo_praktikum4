package tugas4;
import java.util.Scanner;
public class Kabisat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukan tahun : ");
        int tahun = input.nextInt();
        
        if(tahun%4 == 0 && tahun != 0){
            System.out.println("Tahun " + tahun + " adalah tahun kabisat");
        } else {
            System.out.println("Tahun " + tahun + " bukan tahun kabisat");
        }
    }
}
