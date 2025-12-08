package T9;
public class Hewan {
   public void jenis(){
       System.out.println("Macam-macam hewan : ");
   }
   
}

class HewanDua extends Hewan{
    public void tampil(){
        System.out.println("- Hewan berkaki dua ");
        System.out.println("Contoh : Kangguru, ayam, bebek, dinosaurus");
    }
}

class HewanEmpat extends Hewan{
    public void tampil(){
        System.out.println("- Hewan berkaki empat : ");
        System.out.println("Contoh : kucing, anjing, kuda, sapi");
    }
}

class HewanEnam extends Hewan{
    public void tampil(){
        System.out.println("- Hewan berkaki enam :");
        System.out.println("contoh : capung, nyamuk, kupu-kupu");
    }
}

class HewanDelapan extends Hewan{
    public void tampil(){
        System.out.println("- Hewan berkaki delapan : ");
        System.out.println("contoh : kepiting, belalang, laba-laba");
    }
}

