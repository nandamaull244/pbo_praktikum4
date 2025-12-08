/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package T9;

/**
 *
 * @author nandamaulana
 */
public class Hewan2 {
    String nama;
    
    public Hewan2(String n){
        nama = n;
    }
    
    void nyatu(){
        System.out.println(nama + "sedang nyatu");
    }
            
}

class Kucing extends Hewan2{
    public Kucing(String n){
        super(n);
    }
    
    public void display(){
        System.out.println("Nama hewan :" + nama);
    }
}