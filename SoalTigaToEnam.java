/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t10;

/**
 *
 * @author nandamaulana
 */
public class SoalTigaToEnam {
//    String judul;//soal no 3
//    String penulis; // soal no 3
    
    protected String judul; //soal no 4
    protected String penulis;// soal no 4
    
    public SoalTigaToEnam(String j, String p){
        judul = j;
        penulis = p;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    
    
    
    public String getInfoProduk(){
        return judul + " - " + penulis;
    }
}
//soal 6
//public abstract class SoalTigaToEnam {
//
//    protected String judul;
//    protected String penulis;
//
//    public soal3(String j, String p) {
//        this.judul = j;
//        this.penulis = p;
//    }
//
//    public String getJudul() {
//        return judul;
//    }
//
//    public void setJudul(String judul) {
//        this.judul = judul;
//    }
//
//    public String getPenulis() {
//        return penulis;
//    }
//
//    public void setPenulis(String penulis) {
//        this.penulis = penulis;
//    }
//
//    // abstract method
//    public abstract String getInfoProduk();
//}

class Komik extends SoalTigaToEnam{
    int jumlahHalaman;
    public Komik(int h,String j, String p){
        super(j,p);
        jumlahHalaman = h;
    }
    @Override
    public String getInfoProduk(){
        return judul + " - " + penulis + " - " + jumlahHalaman + " halaman";
    }
}

class Games extends SoalTigaToEnam{
    int waktuMain;
    public Games(int w, String j, String p){
        super(j,p);
        waktuMain = w;
    }
    @Override
    public String getInfoProduk(){
        return judul + "- " + penulis + " - " + waktuMain + " jam";
    }
}