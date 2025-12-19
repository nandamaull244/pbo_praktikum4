/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t10;

import T9.*;

/**
 *
 * @author nandamaulana
 */
public class Universitas {
    private DataUniversitas dataU;
    
    public Universitas(DataUniversitas dataU){
        this.dataU = dataU;
    }
    
    void cetakData(){
        this.dataU.cetakNama();
        this.dataU.cetakAlamat();
        this.dataU.cetakTelepon();
        this.dataU.cetakProvinsi();
        this.dataU.cetakNegara();
    }
}
