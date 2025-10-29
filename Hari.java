package tugas4;
import java.util.Scanner;
public class Hari {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pil;
        
        
        System.out.println("1. Hari senin");
        System.out.println("2. Hari selasa");
        System.out.println("3. Hari Rabu");
        System.out.println("4. Hari Kamis");
        System.out.println("5. Hari Jumat");
        System.out.println("6. Hari Sabtu");
        System.out.println("7. Hari Ahad");
        System.out.println("Masukan kode hari : ");
        pil = input.nextInt();
        
        switch(pil){
            case 1 -> System.out.println("Hari senin");
            case 2 -> System.out.println("Hari Selasa");
            case 3 -> System.out.println("Hari Rabu");
            case 4 -> System.out.println("Hari Kamis");
            case 5 -> System.out.println("Hari Jumat");
            case 6 -> System.out.println("Hari Sabtu");
            case 7 -> System.out.println("Hari Ahad");
            default -> System.out.println("pilihan tidak valid");
                
        }
    }
 
}
