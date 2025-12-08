/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package T9;

/**
 *
 * @author nandamaulana
 */
public class Main {
    public static void main(String[] args) {
        HewanDua a = new HewanDua();
        HewanEmpat b = new HewanEmpat();
        HewanEnam c = new HewanEnam();
        HewanDelapan d = new HewanDelapan();
        
        a.tampil();
        b.tampil();
        c.tampil();
        d.tampil();
        
        
        LuasSegitiga s = new LuasSegitiga(10, 5);
        System.out.println(s.hitung());
        
        Kubus k = new Kubus(12);
        System.out.println(k.volume());
        Kucing kuc = new Kucing("udin");
        kuc.nyatu();
        kuc.display();
        
        Komik komik = new Komik(254,"Doraemon", "Fujiko fujio");
        Games game = new Games(12,"GTA", "Rockstar");
        
        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
