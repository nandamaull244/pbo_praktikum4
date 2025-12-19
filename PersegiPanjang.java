package t10;
public class PersegiPanjang extends Bentuk{
    int panjang, lebar;
    public PersegiPanjang(int panjang, int lebar){
        this.panjang = panjang;
        this.lebar = panjang;
    }
    @Override
    float luas(){
        return this.panjang * this.lebar;
    }
}
