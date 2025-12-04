package t8;

class Nilai {
    double[] data;

    Nilai(double[] d){
        data = d;
    }

    Nilai rata(){
        double t = 0;
        for(double x:data) t += x;
        double r = t / data.length;
        return new Nilai(new double[]{r});
    }

    double get(){
        return data[0];
    }
}

public class HitungRata {
    public static void main(String[] args) {
        double[] v = {10,20,30,40};
        Nilai n = new Nilai(v);
        Nilai h = n.rata();
        System.out.println(h.get());
    }
}
