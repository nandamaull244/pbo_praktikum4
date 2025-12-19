/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t10;

/**
 *
 * @author nandamaulana
 */
public class Kendaraan {
    public String model;
    
    public Kendaraan(String m){
        model = m;
    }
    
    public String informasi(){
        return "kendaraan dengan model " + model;
    }
}
