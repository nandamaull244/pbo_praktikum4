/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t10;

/**
 *
 * @author nandamaulana
 */
public class Segitiga extends Bentuk {
    int alas, tinggi;
    
    public Segitiga(int alas, int tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    @Override
    float luas(){
        return (float)(1/2*this.alas*this.tinggi);
    }
}
