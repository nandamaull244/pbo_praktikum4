package t8;

import java.util.Scanner;

public class Pangkat {
    static int pangkat(int a, int b){
        int h = 1;
        for(int i=0;i<b;i++) h *= a;
        return h;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        System.out.println(pangkat(a,b));
    }
}
