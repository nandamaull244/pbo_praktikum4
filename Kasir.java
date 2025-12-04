package t8;

class Transaksi {
    double harga;
    int jumlah;
    double diskon;

    Transaksi(double harga){
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    Transaksi(double harga, int jumlah){
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    Transaksi(double harga, int jumlah, double diskon){
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double total(){
        double t = harga * jumlah;
        t -= t * diskon;
        return t;
    }
}

public class Kasir {
    public static void main(String[] args) {
        Transaksi a = new Transaksi(10000);
        Transaksi b = new Transaksi(20000,2);
        Transaksi c = new Transaksi(15000,3,0.1);

        System.out.println(a.total());
        System.out.println(b.total());
        System.out.println(c.total());
    }
}
