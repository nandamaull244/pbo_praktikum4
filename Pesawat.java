/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t10;

/**
 *
 * @author nandamaulana
 */
public class Pesawat extends Kendaraan{
    String nama;
    String jenis;
    
    public Pesawat(String n, String j, String m){
        super(m);
        nama = n;
        jenis = j;
    }
    @Override
    public String informasi(){
        return "pesawat dengan jenis " + jenis + "dan model " + model + "namanya adalah " + nama;
    }
}
