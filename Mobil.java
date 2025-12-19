/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t10;

/**
 *
 * @author nandamaulana
 */
public class Mobil extends Kendaraan{
    String nama;
    String jenis;
    
    public Mobil(String n, String j, String m){
        super(m);
        nama = n;
        jenis = j;
    }
    @Override
    public String informasi(){
        return "mobil dengan jenis " + jenis + "dan model " + model + "namanya adalah " + nama;
    }
}
