package t10;
public class Lingkaran extends Bentuk{
    int r;
    public Lingkaran(int r){
        this.r = r;
    }
    
    @Override
    float luas(){
       return (float)(3.14*r*r); 
    }
}
