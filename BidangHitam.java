package t8;

public class BidangHitam {
    int panjangLuar, lebarLuar, panjangDalam, lebarDalam;

    BidangHitam(int pL,int lL,int pD,int lD){
        panjangLuar=pL;
        lebarLuar=lL;
        panjangDalam=pD;
        lebarDalam=lD;
    }

    int luasHitam(){
        return (panjangLuar*lebarLuar) - (panjangDalam*lebarDalam);
    }

    public static void main(String[] args) {
        BidangHitam b = new BidangHitam(10,5,8,4);
        System.out.println(b.luasHitam());
    }
}
