/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package T9;

/**
 *
 * @author nandamaulana
 */
public class Produk {
    String judul;
    String penulis;
    
    public Produk(String j, String p){
        judul = j;
        penulis = p;
    }
    
    public String getInfoProduk(){
        return judul + " - " + penulis;
    }
}

class Komik extends Produk{
    int jumlahHalaman;
    public Komik(int h,String j, String p){
        super(j,p);
        jumlahHalaman = h;
    }
    public String getInfoProduk(){
        return judul + " - " + penulis + " - " + jumlahHalaman + " halaman";
    }
}

class Games extends Produk{
    int waktuMain;
    public Games(int w, String j, String p){
        super(j,p);
        waktuMain = w;
    }
    public String getInfoProduk(){
        return judul + "- " + penulis + " - " + waktuMain + " jam";
    }
}