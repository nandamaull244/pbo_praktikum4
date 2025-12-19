package t10;
public class BujurSangkar extends Bentuk {
    int sisi;
    public BujurSangkar(int sisi){
        this.sisi = sisi;
    }
    
    @Override
    float luas(){
        return this.sisi * this.sisi;
    }
}
