/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package T9;

/**
 *
 * @author nandamaulana
 */
 class Segitiga {
    protected double alas;
    protected double tinggi;
    
    public Segitiga(double a, double t){
        alas = a;
        tinggi = t;
    }
}

 class LuasSegitiga extends Segitiga {
     public LuasSegitiga(double a, double t){
         super(a,t);
     }
     
     public double hitung(){
         return 0.5 * alas * tinggi;
     }
 }

