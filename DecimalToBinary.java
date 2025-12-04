package t8;

import java.util.Scanner;

public class DecimalToBinary {
    static String bin(int n){
        String s = "";
        while(n>0){
            s = n%2 + s;
            n/=2;
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(bin(n));
    }
}
