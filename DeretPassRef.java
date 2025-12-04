package t8;

public class DeretPassRef {

    static void ubah(int[] a){
        for(int i=1;i<a.length;i++)
            a[i] = a[i-1]*2;
    }

    public static void main(String[] args) {
        int[] a = new int[5];
        a[0] = 6;
        ubah(a);
        for(int x:a) System.out.print(x+" ");
    }
}
