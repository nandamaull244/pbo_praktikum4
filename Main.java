/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t10;

/**
 *
 * @author nandamaulana
 */
public class Main {
    public static void main(String[] args) {
        //soal no 1
//        Bentuk bentuk = new Bentuk();
//        BujurSangkar bs = new BujurSangkar(3);
//        Lingkaran l = new Lingkaran(5);
//        PersegiPanjang pp = new PersegiPanjang(4,6);
//        Segitiga s = new Segitiga(4,8);
//        
//        System.out.println("luas lingkaran adalah " + l.luas());
        
        
        //soal no 2
        UniversitasSuryakancana unsur = new UniversitasSuryakancana();
        Universitas univ =new Universitas(unsur);
        
        univ.cetakData();
        
        Komik komik = new Komik(123,"walawe","nanda");
        System.out.println(komik.getInfoProduk());
        
        Mobil mobil = new Mobil("Hyundai", "SUV", "Creta");
        String cetakMobil = mobil.informasi();
        System.out.println(cetakMobil);
    }
    
}
