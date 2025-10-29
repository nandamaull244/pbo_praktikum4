package tugas4;
import java.util.Scanner;
public class Kasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Apakah anda memiliki member? ");
        String ans = input.nextLine();
        
        System.out.println("Masukan jumlah belanja : ");
        int belanja = input.nextInt();
        
        System.out.println("Uang yang diberikan : ");
        int uang = input.nextInt();
        
        if(uang < belanja){
            System.out.println("uang kurang pak/bu awkkwwk");
        } else {
             int diskon = 0;
                if(ans.equalsIgnoreCase("ya")){
                    if(belanja > 500000){
                        diskon = 50000;
                    } else if(belanja > 100000){
                        diskon = 15000;
                    } else {
                        diskon= 0;
                    }
                } else if(belanja > 100000){
                    diskon = 10000;
                } else{
                    System.out.println("tidak valid");
                }

                int total = belanja - diskon;
                int kembalian = uang - total;
                System.out.println("total belanja anda : " + total);
                System.out.println("diskon yang didapat : " + diskon);
                System.out.println("uang yang diberikan : " + uang);
                System.out.println("Kembalian : " + kembalian);
        }
        
       
        
    }
    
    
}
